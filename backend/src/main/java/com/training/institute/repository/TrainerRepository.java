package com.training.institute.repository;
import com.training.institute.model.Trainer;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface TrainerRepository extends JpaRepository<Trainer,Long> {
boolean existsByTrainerCode(String code);
}
