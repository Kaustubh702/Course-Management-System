package com.learning.course_management.Repository;

import com.learning.course_management.Model.Course;
import com.learning.course_management.RequestDto.CourseDto;
import com.learning.course_management.ResponseDto.CourseResponseDto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public interface CourseRepo extends JpaRepository<Course,Long> {
    List<Course> findByNameContainingIgnoreCase(String name);
}
