package com.training.institute.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
@Entity @Table(name="courses")
public class Course {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long courseId;
 @Column(nullable=false,unique=true,length=30) @NotBlank private String courseCode;
 @Column(nullable=false,length=120) @NotBlank private String title;
 @Column(nullable=false,length=80) @NotBlank private String category;
 @Column(nullable=false) @Min(1) private Integer durationHours;
 @Column(nullable=false,precision=10,scale=2) @DecimalMin("0.0") private BigDecimal fee;
 @Column(length=1000) private String description;
 @Column(nullable=false) private Boolean active=true;
 public Course() {}
 public Long getCourseId() { return courseId; } public void setCourseId(Long id) { this.courseId=id; }
 public String getCourseCode() { return courseCode; } public void setCourseCode(String value) { this.courseCode=value; }
 public String getTitle() { return title; } public void setTitle(String value) { this.title=value; }
 public String getCategory() { return category; } public void setCategory(String value) { this.category=value; }
 public Integer getDurationHours() { return durationHours; } public void setDurationHours(Integer value) { this.durationHours=value; }
 public BigDecimal getFee() { return fee; } public void setFee(BigDecimal value) { this.fee=value; }
 public String getDescription() { return description; } public void setDescription(String value) { this.description=value; }
 public Boolean getActive() { return active; } public void setActive(Boolean value) { this.active=value; }
}
