package com.learning.course_management.Model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Data
public class Enrollement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long id;

    @ManyToOne
    Student student;

    @ManyToOne
    Course course;

    @Column(nullable = false)
    LocalDate EnrolledDate;
}
