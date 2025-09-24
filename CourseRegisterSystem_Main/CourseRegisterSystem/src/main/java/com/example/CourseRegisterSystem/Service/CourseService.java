package com.example.CourseRegisterSystem.Service;

import com.example.CourseRegisterSystem.Model.Course;
import com.example.CourseRegisterSystem.Model.RegisterCourse;
import com.example.CourseRegisterSystem.Repository.CourseRepository;
import com.example.CourseRegisterSystem.Repository.RegisterCourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    @Autowired
    CourseRepository repository;

    @Autowired
    RegisterCourseRepository regRepository;

    public List<Course> showCourse()
    {
        return repository.findAll();
    }

    public List<RegisterCourse> showRegisterCourse()
    {
        return regRepository.findAll();  // JPA taking data from db. how to give directly ti list .so create object using setter a value ,to jackson library take value and getting attributes to create json
    }

    public void addaddRegister(String name, String emailId, String course) {
        RegisterCourse r=new RegisterCourse(name,emailId,course);  // giving to attributes via constructor
        regRepository.save(r); // (getting) taking attribute this JPA for insert values;
    }
}
