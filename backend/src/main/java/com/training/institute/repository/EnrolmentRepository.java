package com.training.institute.repository;
import com.training.institute.model.Enrolment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface EnrolmentRepository extends JpaRepository<Enrolment,Long> {
long countByBatch_BatchIdAndStatusNot(Long id,String status); long countByBatch_BatchIdAndStatus(Long id,String status); boolean existsByStudent_StudentIdAndBatch_BatchIdAndStatusNot(Long studentId,Long batchId,String status);
}
