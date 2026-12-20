package com.training.institute.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
@Entity @Table(name="trainers")
public class Trainer {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long trainerId;
 @Column(nullable=false,unique=true,length=30) @NotBlank private String trainerCode;
 @Column(nullable=false,length=120) @NotBlank private String fullName;
 @Column(nullable=false,unique=true) @Email @NotBlank private String email;
 private String phone;
 @Column(nullable=false,length=150) @NotBlank private String expertise;
 @Column(nullable=false) private Boolean active=true;
 public Trainer() {}
 public Long getTrainerId() { return trainerId; } public void setTrainerId(Long id) { this.trainerId=id; }
 public String getTrainerCode() { return trainerCode; } public void setTrainerCode(String value) { this.trainerCode=value; }
 public String getFullName() { return fullName; } public void setFullName(String value) { this.fullName=value; }
 public String getEmail() { return email; } public void setEmail(String value) { this.email=value; }
 public String getPhone() { return phone; } public void setPhone(String value) { this.phone=value; }
 public String getExpertise() { return expertise; } public void setExpertise(String value) { this.expertise=value; }
 public Boolean getActive() { return active; } public void setActive(Boolean value) { this.active=value; }
}
