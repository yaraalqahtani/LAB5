package com.example.trackersystem.projectController;

import com.example.trackersystem.ApiResponse.ApiResponse;
import com.example.trackersystem.Model.Project;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/project")
public class ProjectController {
    ArrayList<Project> projectArrayList = new ArrayList<>();

    @GetMapping("/get-mapping")
    public ArrayList<Project> getProject() {
        return projectArrayList;
    }

    @PostMapping("/add-project")
    public ApiResponse addProject(@RequestBody Project project) {
        projectArrayList.add(project);
        return new ApiResponse("project added");
    }

    @PutMapping("/update-project/{index}")

    public ApiResponse updateProject(@PathVariable int index, @RequestBody Project project) {
        projectArrayList.set(index, project);
        return new ApiResponse("update project is done");
    }

    @DeleteMapping("/delete-project/{index}")
    public ApiResponse deleteProject(@PathVariable int index) {
        projectArrayList.remove(index);
        return new ApiResponse("project delete is done");
    }

//    Change the project status as done or not done
@PutMapping("/Change/{index}/{status}")
    public ApiResponse Change(@PathVariable int index, @PathVariable boolean status) {
       projectArrayList.get(index).setStatus(status);
       return new ApiResponse("change is done");
    }

    //    . Search for a project by given title
    @GetMapping("/Search/{title}")
    public Project Search(@PathVariable String title) {
        for (Project project : projectArrayList)
            if (project.getTitle().equals(title)) {
                return project;
            }
        return null;
    }
//. Display All project for one company by companyName.
@GetMapping("display/{companyName}")
    public ArrayList<Project> display(@PathVariable String companyName) {
        ArrayList<Project> companyProject = new ArrayList<>();
        for (Project project : projectArrayList) {
            if (project.getCompanyName().equals(companyName)){
                companyProject.add(project);
            }
        }
        return companyProject;
    }

}