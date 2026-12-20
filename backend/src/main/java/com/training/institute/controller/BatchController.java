package com.training.institute.controller;
import com.training.institute.model.Batch; import com.training.institute.repository.BatchRepository; import com.training.institute.service.InstituteService;
import org.springframework.web.bind.annotation.*; import org.springframework.http.*; import jakarta.validation.Valid; import java.util.*;
@RestController @RequestMapping("/api/batches")
public class BatchController {
 private final BatchRepository repository; private final InstituteService service;
 public BatchController(BatchRepository r,InstituteService s){repository=r;service=s;}
 @GetMapping public List<Batch> all(){return repository.findAll();}
 @GetMapping("/{id}") public Batch one(@PathVariable Long id){return repository.findById(id).orElseThrow(()->new NoSuchElementException("Batch not found"));}
 @PostMapping public ResponseEntity<Batch> create(@Valid @RequestBody Batch body){return ResponseEntity.status(HttpStatus.CREATED).body(service.saveBatch(body));}
 @PutMapping("/{id}") public Batch update(@PathVariable Long id,@Valid @RequestBody Batch body){if(!repository.existsById(id))throw new NoSuchElementException("Batch not found"); body.setBatchId(id); return service.updateBatch(id,body);}
 private void bodyId(Batch body,Long id){}
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){service.deleteBatch(id);return ResponseEntity.noContent().build();}
}
