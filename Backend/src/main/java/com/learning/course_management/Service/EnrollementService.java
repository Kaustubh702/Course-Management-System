package com.learning.course_management.Service;

import com.learning.course_management.Model.Course;
import com.learning.course_management.Model.Enrollement;
import com.learning.course_management.Model.Student;
import com.learning.course_management.Repository.CourseRepo;
import com.learning.course_management.Repository.EnrollementRepo;
import com.learning.course_management.Repository.StudentRepo;
import com.learning.course_management.RequestDto.EnrollementRequestDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class EnrollementService {

    @Autowired
    StudentRepo studentRepo;

    @Autowired
    EnrollementRepo enrollementRepo;

    @Autowired
    CourseRepo courseRepo;

    public Enrollement enrollStudent(EnrollementRequestDto enrollementRequestDto) {
         Student student=studentRepo.findByEmail((enrollementRequestDto.getStudentEmail()));
         Enrollement enrollement=new Enrollement();
         enrollement.setStudent(student);
         Course course=courseRepo.findById(enrollementRequestDto.getCourseId()).orElseThrow();
         enrollement.setCourse(course);
         enrollement.setEnrolledDate(LocalDate.now());

         return enrollementRepo.save(enrollement);
    }
}
