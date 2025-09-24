package com.example.CourseRegisterSystem.Controller;

import com.example.CourseRegisterSystem.Model.Course;
import com.example.CourseRegisterSystem.Model.RegisterCourse;
import com.example.CourseRegisterSystem.Service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins ="http://127.0.0.1:5500/")
public class CourseController {
    @Autowired
    CourseService service;



    @GetMapping("course")
    public List<Course> showCourse()
    {
        return service.showCourse();
    }
    @GetMapping("registerCourse")
    public List<RegisterCourse> showRegisterCourse()
    {
        return service.showRegisterCourse();
    }
    @PostMapping("registerCourse")
    public ResponseEntity<String> addRegister(@RequestParam ("name") String name,@RequestParam("emailId") String emailId,@RequestParam("course") String course)
    {
        service.addaddRegister(name,emailId,course);
        return new ResponseEntity<>("Created", HttpStatus.CREATED);
    }

}
