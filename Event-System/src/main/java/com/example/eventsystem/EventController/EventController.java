package com.example.eventsystem.EventController;

import com.example.eventsystem.ApiResponse.ApiResponse;
import com.example.eventsystem.Model.Event;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/event")
public class EventController {
    ArrayList<Event>eventArrayList=new ArrayList<>();
    @GetMapping("/get-event")
    public ArrayList<Event> getEvent(){
        return eventArrayList;
    }
    @PostMapping("/add-event")
    public ApiResponse addEvent(@RequestBody Event event){
        eventArrayList.add(event);
        return new ApiResponse("event add is done");
    }
    @PutMapping("/update-event/{index}")
    public ApiResponse updateEvent(@PathVariable int index,@RequestBody Event event){
      eventArrayList.set(index,event);
      return new ApiResponse("event update is done");
    }
    @DeleteMapping("/delete-event/{index}")
    public ApiResponse deleteEvent(@PathVariable int index){
        eventArrayList.remove(index);
        return new ApiResponse("event delete is done");
    }

//    . Change capacity
    @PutMapping("/change-capacity/{index}/{capacity}")
    public ApiResponse  changeCapacity(@PathVariable int index,@PathVariable int capacity ){
        if (capacity>0) {
            eventArrayList.get(index).setCapacity(capacity);
            return new ApiResponse("capacity Change is done");
        }
        return new ApiResponse("capacity is not allowed");
    }
//. Search for a event by given id
    @GetMapping("/Search/{id}")
    public Event Search(@PathVariable String id){
        for(Event event:eventArrayList){
            if (event.getId().equals(id)) {
                return event;
            }
        }
        return null;
    }
}
