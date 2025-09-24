package com.example.CourseRegisterSystem.Repository;

import com.example.CourseRegisterSystem.Model.RegisterCourse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RegisterCourseRepository extends JpaRepository<RegisterCourse,Integer> {
}
