package com.learning.course_management.Controller;

import com.learning.course_management.Model.Course;
import com.learning.course_management.RequestDto.CourseDto;
import com.learning.course_management.ResponseDto.CourseResponseDto;
import com.learning.course_management.Service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/course")
@CrossOrigin("*")
public class CourseController {

    @Autowired
    CourseService courseService;
    @PostMapping("/create")
    public Course createCourse(@RequestBody CourseDto coursedto){
       return courseService.createCourse(coursedto);
    }

    @GetMapping("/allCourses")
    public List<Course> getAllCourses(){
        return courseService.getAllCourses();
    }
    @GetMapping("/{str}")
    public List<Course> getCoursebyname(@PathVariable String str){
        return courseService.findbyname(str);
    }
}
