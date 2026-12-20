package com.training.institute.controller;
import com.training.institute.model.Trainer; import com.training.institute.repository.TrainerRepository; import com.training.institute.service.InstituteService;
import org.springframework.web.bind.annotation.*; import org.springframework.http.*; import jakarta.validation.Valid; import java.util.*;
@RestController @RequestMapping("/api/trainers")
public class TrainerController {
 private final TrainerRepository repository; private final InstituteService service;
 public TrainerController(TrainerRepository r,InstituteService s){repository=r;service=s;}
 @GetMapping public List<Trainer> all(){return repository.findAll();}
 @GetMapping("/{id}") public Trainer one(@PathVariable Long id){return repository.findById(id).orElseThrow(()->new NoSuchElementException("Trainer not found"));}
 @PostMapping public ResponseEntity<Trainer> create(@Valid @RequestBody Trainer body){return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(body));}
 @PutMapping("/{id}") public Trainer update(@PathVariable Long id,@Valid @RequestBody Trainer body){if(!repository.existsById(id))throw new NoSuchElementException("Trainer not found"); body.setTrainerId(id); return repository.save(body);}
 private void bodyId(Trainer body,Long id){}
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){service.deleteTrainer(id);return ResponseEntity.noContent().build();}
}
