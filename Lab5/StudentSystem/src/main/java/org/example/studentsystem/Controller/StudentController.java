package org.example.studentsystem.Controller;

import org.example.studentsystem.ApiResponse.ApiResponse;
import org.example.studentsystem.Model.Student;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("api/v1/student")
public class StudentController {
    ArrayList<Student> students = new ArrayList<>();

    @PostMapping("/addstudent")
    public ApiResponse addStudent(@RequestBody Student student){
        students.add(student);
        return new ApiResponse("A new Student was added successfully");
    }

    @GetMapping("/getstudents")
    public ArrayList<Student> getStudents(){
        return students;
    }

    @PutMapping("/updatestudent/{id}")
    public ApiResponse updateStudent(@RequestBody Student student, @PathVariable Integer id){
        for (int i = 0; i < students.size(); i++){
            if(students.get(i).getId().equals(id)){
                students.set(i, student);
                return new ApiResponse("Student was updated successfully.");
            }
        }
        return new ApiResponse("Student with the specified ID does not exist");
    }

    @DeleteMapping("/deletestudent")
    public ApiResponse deleteStudent(@RequestBody Integer id){
        for(Student student: students){
            if(student.getId().equals(id)){
                students.remove(student);
                return new ApiResponse("Student was deleted successfully");
            }
        }
        return new ApiResponse("Student with the specified ID does not exist");
    }

    @GetMapping("/showhonors/{honorType}")
    public ArrayList<Student> showHonors(@PathVariable String honorType){
        ArrayList<Student> honorStudents = new ArrayList<>();
        for(Student student: students) {
            if (honorType.equalsIgnoreCase("firstHonor")) {
                if(student.getGPA() >= 3.75){
                    honorStudents.add(student);
                }
            }else if(honorType.equalsIgnoreCase("secondHonor")){
                if(student.getGPA() >= 3.5 && student.getGPA() < 3.75){
                    honorStudents.add(student);
                }
            }else if(honorType.equalsIgnoreCase("thirdHonor")){
                if (student.getGPA() >= 3.0 && student.getGPA() < 3.5) {
                    honorStudents.add(student);
                }
            }
        }
        return honorStudents;
    }


    @GetMapping("/showaboveaverage")
    public ArrayList<Student> showAboveAverageStudents(){
        ArrayList<Student> aboveAverageStudents = new ArrayList<>();
        Double sum = 0.0, average = 0.0;
        for(Student student: students){
            sum += student.getGPA();
        }
        average = sum / students.size();

        for(Student student: students){
            if(student.getGPA() > average){
                aboveAverageStudents.add(student);
            }
        }
        return aboveAverageStudents;
    }
}
