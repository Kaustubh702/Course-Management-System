package com.learning.course_management.Repository;

import com.learning.course_management.Model.Enrollement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;

@Repository
public interface EnrollementRepo extends JpaRepository<Enrollement,Long> {

}
