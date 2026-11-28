package com.example.ucs067.studentmanagement;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.util.*;
@Entity
public class Student {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotBlank(message="Name is required") private String name;
 @NotBlank @Email(message="Valid email required") private String email;
 @OneToMany(mappedBy="student", cascade=CascadeType.ALL, orphanRemoval=true)
 private List<Course> courses = new ArrayList<>();
 public Student(){}
 public Student(String n,String e){this.name=n;this.email=e;}
 public Long getId(){return id;} public void setId(Long id){this.id=id;}
 public String getName(){return name;} public void setName(String n){this.name=n;}
 public String getEmail(){return email;} public void setEmail(String e){this.email=e;}
 public List<Course> getCourses(){return courses;} public void setCourses(List<Course> c){this.courses=c;}
}
