package org.example.projecttracker.Controller;

import org.example.projecttracker.ApiResponse.ApiResponse;
import org.example.projecttracker.Model.Project;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/project")
public class ProjectController {
    ArrayList<Project> projects = new ArrayList<>();

    @PostMapping("/addproject")
    public ApiResponse addProject(@RequestBody Project project){
        projects.add(project);
        return new ApiResponse("Project Added Successfully.");
    }

    @GetMapping("/getprojects")
    public ArrayList<Project> getProjects(){
        return projects;
    }

    @PutMapping("/updateproject/{id}")
    public ApiResponse updateProject(@PathVariable Integer id, @RequestBody Project project){
        for(int i = 0; i < projects.size(); i++){
            if(projects.get(i).getId().equals(id)){
                projects.set(i, project);
                return new ApiResponse("Project Updated Successfully");
            }
        }
        return new ApiResponse("Project with the specified ID does not exist!");
    }


    @DeleteMapping("/deleteproject")
    public ApiResponse deleteProject(@RequestBody Integer id){
        for(Project project: projects){
            if(project.getId().equals(id)){
                projects.remove(project);
                return new ApiResponse("Project Removed Successfully");
            }
        }
        return new ApiResponse("Project with the specified ID does not exist!");
    }


    @PutMapping("/changestatus")
    public ApiResponse changeStatus(@RequestBody Integer id){
        for(Project project: projects){
            if(project.getId().equals(id)){
                if(project.getStatus().equalsIgnoreCase("Not Done")){
                    project.setStatus("Done");
                    return new ApiResponse("Project status changed successfully");
                }else{
                    project.setStatus("Not Done");
                    return new ApiResponse("Project status changed successfully");
                }
            }
        }
        return new ApiResponse("Project with the specified ID does not exist!");
    }

    @GetMapping("/searchprojectsnytitle/{title}")
    public Project searchProjectByTitle(@PathVariable String title){
        for(Project project: projects){
            if(project.getTitle().equalsIgnoreCase(title)){
                return project;
            }
        }
        return null;
    }

    @GetMapping("/companyprojects/{companyName}")
    public ArrayList<Project> companyProjects(@PathVariable String companyName){
        ArrayList<Project> companyProjects = new ArrayList<>();
        for(Project project: projects){
            if (project.getCompanyName().equalsIgnoreCase(companyName)){
                companyProjects.add(project);
            }
        }
        return companyProjects;
    }
}
