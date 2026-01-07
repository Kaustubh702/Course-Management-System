package com.learning.course_management.Service;

import com.learning.course_management.Model.Course;
import com.learning.course_management.Repository.CourseRepo;
import com.learning.course_management.RequestDto.CourseDto;
import com.learning.course_management.ResponseDto.CourseResponseDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CourseService {

    @Autowired
    CourseRepo courseRepo;
    public Course createCourse(CourseDto courseDto){
        Course course=new Course();
        course.setName(courseDto.getName());
        course.setInstructor(courseDto.getInstructor());
        course.setDuration(courseDto.getDuration());
        course.setStatus(courseDto.getStatus());

        return courseRepo.save(course);
    }

    public List<Course> getAllCourses(){
        return courseRepo.findAll();
    }

    public List<Course> findbyname(String str){
        return courseRepo.findByNameContainingIgnoreCase(str);

    }
}
