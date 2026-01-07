package com.learning.course_management.Model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long id;

    @Column(nullable = false)
    String name;

    @Column(nullable = false)
    String instructor;

    @Column(nullable = false)
    int duration;

    @Column(nullable = false)
    String status;
}
