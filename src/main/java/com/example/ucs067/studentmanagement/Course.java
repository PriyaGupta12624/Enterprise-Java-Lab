package com.example.ucs067.studentmanagement;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
@Entity
public class Course {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotBlank private String title;
 @ManyToOne @JoinColumn(name="student_id") private Student student;
 public Course(){}
 public Long getId(){return id;} public void setId(Long id){this.id=id;}
 public String getTitle(){return title;} public void setTitle(String t){this.title=t;}
 public Student getStudent(){return student;} public void setStudent(Student s){this.student=s;}
}
