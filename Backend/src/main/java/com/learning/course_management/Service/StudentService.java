package com.learning.course_management.Service;

import com.learning.course_management.Model.Student;
import com.learning.course_management.Repository.StudentRepo;
import com.learning.course_management.RequestDto.LoginDto;
import com.learning.course_management.RequestDto.StudentRegistrationDto;
import com.learning.course_management.ResponseDto.StudentResponseDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    @Autowired
    StudentRepo studentRepo;
    public Student register(StudentRegistrationDto registrationDto){
        Student student=new Student();
        student.setName(registrationDto.getName());
        student.setEmail(registrationDto.getEmail());
        student.setPassward(registrationDto.getPassword());

        return studentRepo.save(student);
    }

    public StudentResponseDto login(LoginDto logindto){
          Student student=studentRepo.findByEmail(logindto.getEmail());
          if(student==null){
              throw new RuntimeException("user not found in the database");
          }
          if(student.getPassward().equals(logindto.getPassword())){
              StudentResponseDto responsedto=new StudentResponseDto();
              responsedto.setEmail(student.getEmail());
              responsedto.setName(student.getName());

              return responsedto;
          }
          return null;

    }
}
