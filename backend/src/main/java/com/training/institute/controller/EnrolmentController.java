package com.training.institute.controller;
import com.training.institute.model.Enrolment; import com.training.institute.repository.EnrolmentRepository; import com.training.institute.service.InstituteService;
import org.springframework.web.bind.annotation.*; import org.springframework.http.*; import jakarta.validation.Valid; import java.util.*;
@RestController @RequestMapping("/api/enrolments")
public class EnrolmentController {
 private final EnrolmentRepository repository; private final InstituteService service;
 public EnrolmentController(EnrolmentRepository r,InstituteService s){repository=r;service=s;}
 @GetMapping public List<Enrolment> all(){return repository.findAll();}
 @GetMapping("/{id}") public Enrolment one(@PathVariable Long id){return repository.findById(id).orElseThrow(()->new NoSuchElementException("Enrolment not found"));}
 @PostMapping public ResponseEntity<Enrolment> create(@Valid @RequestBody Enrolment body){return ResponseEntity.status(HttpStatus.CREATED).body(service.saveEnrolment(body));}
 @PutMapping("/{id}") public Enrolment update(@PathVariable Long id,@Valid @RequestBody Enrolment body){if(!repository.existsById(id))throw new NoSuchElementException("Enrolment not found"); body.setEnrollmentId(id); return service.updateEnrolment(id,body);}
 private void bodyId(Enrolment body,Long id){}
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){service.deleteEnrolment(id);return ResponseEntity.noContent().build();}
}
