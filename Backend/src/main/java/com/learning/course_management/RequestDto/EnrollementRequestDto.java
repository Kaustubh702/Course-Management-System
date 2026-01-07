package com.learning.course_management.RequestDto;

import lombok.Data;

@Data
public class EnrollementRequestDto {
    String studentEmail;
    long courseId;
}
