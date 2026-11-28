package com.example.ucs067.studentmanagement;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface StudentRepository extends JpaRepository<Student, Long> {
 List<Student> findByNameContainingIgnoreCase(String name);
 Optional<Student> findByEmail(String email);
}
