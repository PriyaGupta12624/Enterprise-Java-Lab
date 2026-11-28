package com.example.ucs067.studentmanagement;
import jakarta.validation.Valid;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
public class HelloController {
 private final StudentRepository repo;
 public HelloController(StudentRepository repo){ this.repo=repo; }
 @GetMapping("/hello") public String hello(){ return "Hello, Enterprise Java!"; }
 @GetMapping("/students")
 public Page<Student> getStudents(@RequestParam(defaultValue="0") int page,
  @RequestParam(defaultValue="5") int size,
  @RequestParam(defaultValue="id") String sortBy){
   return repo.findAll(PageRequest.of(page, size, Sort.by(sortBy)));
 }
 @GetMapping("/students/{id}") public Student getById(@PathVariable Long id){
   return repo.findById(id).orElseThrow(()->new StudentNotFoundException(id));
 }
 @PostMapping("/students") public Student add(@Valid @RequestBody Student s){
   if(s.getCourses()!=null) s.getCourses().forEach(c->c.setStudent(s));
   return repo.save(s);
 }
 @PutMapping("/students/{id}") public Student update(@PathVariable Long id, @Valid @RequestBody Student u){
   Student s = repo.findById(id).orElseThrow(()->new StudentNotFoundException(id));
   s.setName(u.getName()); s.setEmail(u.getEmail()); return repo.save(s);
 }
 @DeleteMapping("/students/{id}") public ResponseEntity<String> delete(@PathVariable Long id){
   if(!repo.existsById(id)) throw new StudentNotFoundException(id);
   repo.deleteById(id); return ResponseEntity.ok("Student deleted successfully");
 }
}
