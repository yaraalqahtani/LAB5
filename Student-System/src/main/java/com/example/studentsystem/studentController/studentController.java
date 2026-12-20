package com.example.studentsystem.studentController;

import com.example.studentsystem.ApiResponce.ApiResponse;
import com.example.studentsystem.Model.Student;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;


@RestController
@RequestMapping("/api/v1/student")
public class studentController {
    ArrayList<Student>studentArrayList=new ArrayList<>();

//    . Display all students.
    @GetMapping("/get-student")
    public ArrayList<Student>getStudent(){
        return studentArrayList;
    }
//    . Create a new student (ID, name, age, degree, GPA)
    @PostMapping("/add-student")
public ApiResponse addStudent(@RequestBody Student student){
        studentArrayList.add(student);
return new ApiResponse("Student added");
}

//. Update a student
    @PutMapping("/update-student/{index}")
    public ApiResponse updateStudent(@PathVariable int index,@RequestBody Student student){
        studentArrayList.set(index,student);
        return new ApiResponse("Student update" );
    }
//    . Delete a student
    @DeleteMapping("/delete-student/{index}")
    public ApiResponse deleteStudent(@PathVariable int index){
        studentArrayList.remove(index);
        return  new ApiResponse("student deleted");
    }
//. Based on GPA, classify students into honors categories.
@GetMapping("/honors/{GPA}")
public ApiResponse honors(@PathVariable double GPA){
        if (GPA>=4.75){
            return new ApiResponse(" First class honors");
        }else if (GPA>=4.5){
            return new ApiResponse(" Second  class honors");
        }else {
            return new ApiResponse("no honors");
        }
}
//. Display a group of students whose GPA is greater than the average
//    GPA.
    @GetMapping("/studentsGPA")
    public ArrayList<Student>studentsGPA(){

        ArrayList<Student>studentsGreater=new ArrayList<>();
       int  count=0;
       double sum=0;
        for (Student student:studentArrayList) {
            sum = (student.getGPA() + sum);
            count++;
        }
        if(count==0){
            return studentsGreater;
        }
          double average=sum/count;
        for (Student student:studentArrayList){
            if (student.getGPA()>average){
                studentsGreater.add(student);
            }
        }return studentsGreater;
    }

}
