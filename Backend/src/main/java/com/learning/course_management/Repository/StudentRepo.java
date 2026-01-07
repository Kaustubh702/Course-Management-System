package com.learning.course_management.Repository;

import com.learning.course_management.Model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;

@Repository  // you can also remove it no matters it will work
public interface StudentRepo extends JpaRepository<Student,Long> {

    Student findByEmail(String email);
}
