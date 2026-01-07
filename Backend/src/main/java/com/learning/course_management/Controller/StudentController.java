package com.learning.course_management.Controller;

import com.learning.course_management.Model.Student;
import com.learning.course_management.RequestDto.StudentRegistrationDto;
import com.learning.course_management.RequestDto.LoginDto;
import com.learning.course_management.ResponseDto.StudentResponseDto;
import com.learning.course_management.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
@CrossOrigin("*")
public class StudentController {

    @Autowired
    StudentService studentService;
    @PostMapping("/register")
    public Student studentRegistration(@RequestBody StudentRegistrationDto registrationDto){
        return studentService.register(registrationDto);
    }

    @PostMapping("/login")
    public StudentResponseDto studentLogin(@RequestBody LoginDto logindto){
         return studentService.login(logindto);
    }

}
