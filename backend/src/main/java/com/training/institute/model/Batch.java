package com.training.institute.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
@Entity @Table(name="batches")
public class Batch {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long batchId;
 @Column(nullable=false,unique=true,length=30) @NotBlank private String batchCode;
 @ManyToOne(optional=false) @JoinColumn(name="course_id") @NotNull private Course course;
 @ManyToOne(optional=false) @JoinColumn(name="trainer_id") @NotNull private Trainer trainer;
 @Column(nullable=false) @NotNull private LocalDate startDate;
 @Column(nullable=false) @NotNull private LocalDate endDate;
 @Column(nullable=false,length=20) @NotBlank private String mode;
 @Column(nullable=false) @Min(1) private Integer capacity;
 @Column(nullable=false,length=20) private String status="PLANNED";
 public Batch() {}
 public Long getBatchId() { return batchId; } public void setBatchId(Long id) { this.batchId=id; }
 public String getBatchCode() { return batchCode; } public void setBatchCode(String value) { this.batchCode=value; }
 public Course getCourse() { return course; } public void setCourse(Course value) { this.course=value; }
 public Trainer getTrainer() { return trainer; } public void setTrainer(Trainer value) { this.trainer=value; }
 public LocalDate getStartDate() { return startDate; } public void setStartDate(LocalDate value) { this.startDate=value; }
 public LocalDate getEndDate() { return endDate; } public void setEndDate(LocalDate value) { this.endDate=value; }
 public String getMode() { return mode; } public void setMode(String value) { this.mode=value; }
 public Integer getCapacity() { return capacity; } public void setCapacity(Integer value) { this.capacity=value; }
 public String getStatus() { return status; } public void setStatus(String value) { this.status=value; }
}
