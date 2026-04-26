package org.example.events.Controller;


import org.example.events.ApiResponse.ApiResponse;
import org.example.events.Model.Event;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/event")
public class EventController {
    ArrayList<Event> events = new ArrayList<>();

    @PostMapping("/addevent")
    public ApiResponse addEvent(@RequestBody Event event){
        events.add(event);
        return new ApiResponse("Event added successfully");
    }

    @GetMapping("/getevents")
    public ArrayList<Event> events(){
        return events;
    }


    @PutMapping("/updateevent/{id}")
    public ApiResponse updateEvent(@PathVariable Integer id, @RequestBody Event event){
        for(int i = 0; i < events.size(); i++){
            if(events.get(i).getId().equals(id)){
                events.set(i, event);
                return new ApiResponse("Event updated successfully");
            }
        }
        return new ApiResponse("Event with the specified ID does not exist!");
    }

    @DeleteMapping("/deleteevent")
    public ApiResponse deleteEvent(@RequestBody Integer id){
        for(Event event: events){
            if(event.getId().equals(id)){
                events.remove(event);
                return new ApiResponse("Event deleted successfully");
            }
        }
        return new ApiResponse("Event with the specified ID does not exist!");
    }


    @PutMapping("/changecapacity/{id}")
    public ApiResponse changeCapacity(@PathVariable Integer id, @RequestBody Integer newCapacity){
        for(Event event: events){
            if(event.getId().equals(id)){
                event.setCapacity(newCapacity);
                return new ApiResponse("Capacity of the event changed successfully");
            }
        }
        return new ApiResponse("Event with the specified ID does not exist!");
    }

    @GetMapping("/searchbyid/{id}")
    public Event searchEventById(@PathVariable Integer id){
        for(Event event: events){
            if(event.getId().equals(id)){
                return event;
            }
        }
        return null;
    }

}
