package com.training.institute.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
@Entity @Table(name="students")
public class Student {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long studentId;
 @Column(nullable=false,unique=true,length=30) @NotBlank private String studentCode;
 @Column(nullable=false,length=120) @NotBlank private String fullName;
 @Column(nullable=false,unique=true) @Email @NotBlank private String email;
 private String phone;
 private String qualification;
 @Column(nullable=false) @NotNull private LocalDate registrationDate;
 @Column(nullable=false,length=20) private String status="ACTIVE";
 public Student() {}
 public Long getStudentId() { return studentId; } public void setStudentId(Long id) { this.studentId=id; }
 public String getStudentCode() { return studentCode; } public void setStudentCode(String value) { this.studentCode=value; }
 public String getFullName() { return fullName; } public void setFullName(String value) { this.fullName=value; }
 public String getEmail() { return email; } public void setEmail(String value) { this.email=value; }
 public String getPhone() { return phone; } public void setPhone(String value) { this.phone=value; }
 public String getQualification() { return qualification; } public void setQualification(String value) { this.qualification=value; }
 public LocalDate getRegistrationDate() { return registrationDate; } public void setRegistrationDate(LocalDate value) { this.registrationDate=value; }
 public String getStatus() { return status; } public void setStatus(String value) { this.status=value; }
}
