package com.training.institute.repository;
import com.training.institute.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface CourseRepository extends JpaRepository<Course,Long> {
boolean existsByCourseCode(String code);
}
