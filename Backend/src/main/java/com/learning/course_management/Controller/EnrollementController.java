package com.learning.course_management.Controller;


import com.learning.course_management.Model.Enrollement;
import com.learning.course_management.RequestDto.EnrollementRequestDto;
import com.learning.course_management.Service.EnrollementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Enrollement")
@CrossOrigin("*")
public class EnrollementController {

    @Autowired
    EnrollementService enrollementService;

    @PostMapping("/create")
    public Enrollement enrollStudent(@RequestBody EnrollementRequestDto enrollementRequestDto){
        return enrollementService.enrollStudent(enrollementRequestDto);
    }
}
