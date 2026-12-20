package com.training.institute.repository;
import com.training.institute.model.Batch;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface BatchRepository extends JpaRepository<Batch,Long> {
boolean existsByBatchCode(String code);
}
