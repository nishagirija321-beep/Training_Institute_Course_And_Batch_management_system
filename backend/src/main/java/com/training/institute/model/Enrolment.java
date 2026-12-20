package com.training.institute.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
@Entity @Table(name="enrolments")
public class Enrolment {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long enrollmentId;
 @ManyToOne(optional=false) @JoinColumn(name="student_id") @NotNull private Student student;
 @ManyToOne(optional=false) @JoinColumn(name="batch_id") @NotNull private Batch batch;
 @Column(nullable=false) @NotNull private LocalDate enrollmentDate;
 @Column(nullable=false,length=20) @NotBlank private String status="ENROLLED";
 @Column(nullable=false,precision=5,scale=2) @DecimalMin("0.0") @DecimalMax("100.0") private BigDecimal attendancePercentage=BigDecimal.ZERO;
 @Column(length=500) private String remarks;
 public Enrolment() {}
 public Long getEnrollmentId() { return enrollmentId; } public void setEnrollmentId(Long id) { this.enrollmentId=id; }
 public Student getStudent() { return student; } public void setStudent(Student value) { this.student=value; }
 public Batch getBatch() { return batch; } public void setBatch(Batch value) { this.batch=value; }
 public LocalDate getEnrollmentDate() { return enrollmentDate; } public void setEnrollmentDate(LocalDate value) { this.enrollmentDate=value; }
 public String getStatus() { return status; } public void setStatus(String value) { this.status=value; }
 public BigDecimal getAttendancePercentage() { return attendancePercentage; } public void setAttendancePercentage(BigDecimal value) { this.attendancePercentage=value; }
 public String getRemarks() { return remarks; } public void setRemarks(String value) { this.remarks=value; }
}
