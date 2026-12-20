package com.training.institute.controller;
import com.training.institute.model.Student; import com.training.institute.repository.StudentRepository; import com.training.institute.service.InstituteService;
import org.springframework.web.bind.annotation.*; import org.springframework.http.*; import jakarta.validation.Valid; import java.util.*;
@RestController @RequestMapping("/api/students")
public class StudentController {
 private final StudentRepository repository; private final InstituteService service;
 public StudentController(StudentRepository r,InstituteService s){repository=r;service=s;}
 @GetMapping public List<Student> all(){return repository.findAll();}
 @GetMapping("/{id}") public Student one(@PathVariable Long id){return repository.findById(id).orElseThrow(()->new NoSuchElementException("Student not found"));}
 @PostMapping public ResponseEntity<Student> create(@Valid @RequestBody Student body){return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(body));}
 @PutMapping("/{id}") public Student update(@PathVariable Long id,@Valid @RequestBody Student body){if(!repository.existsById(id))throw new NoSuchElementException("Student not found"); body.setStudentId(id); return repository.save(body);}
 private void bodyId(Student body,Long id){}
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){service.deleteStudent(id);return ResponseEntity.noContent().build();}
}
