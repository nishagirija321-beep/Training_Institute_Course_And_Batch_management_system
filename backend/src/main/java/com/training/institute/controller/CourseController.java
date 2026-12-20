package com.training.institute.controller;
import com.training.institute.model.Course; import com.training.institute.repository.CourseRepository; import com.training.institute.service.InstituteService;
import org.springframework.web.bind.annotation.*; import org.springframework.http.*; import jakarta.validation.Valid; import java.util.*;
@RestController @RequestMapping("/api/courses")
public class CourseController {
 private final CourseRepository repository; private final InstituteService service;
 public CourseController(CourseRepository r,InstituteService s){repository=r;service=s;}
 @GetMapping public List<Course> all(){return repository.findAll();}
 @GetMapping("/{id}") public Course one(@PathVariable Long id){return repository.findById(id).orElseThrow(()->new NoSuchElementException("Course not found"));}
 @PostMapping public ResponseEntity<Course> create(@Valid @RequestBody Course body){return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(body));}
 @PutMapping("/{id}") public Course update(@PathVariable Long id,@Valid @RequestBody Course body){if(!repository.existsById(id))throw new NoSuchElementException("Course not found"); body.setCourseId(id); return repository.save(body);}
 private void bodyId(Course body,Long id){}
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){service.deleteCourse(id);return ResponseEntity.noContent().build();}
}
