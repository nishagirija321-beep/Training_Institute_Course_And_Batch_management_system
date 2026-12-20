package com.training.institute.repository;
import com.training.institute.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface StudentRepository extends JpaRepository<Student,Long> {
boolean existsByStudentCode(String code);
}
