package com.example.studentapi.controller;

import com.example.studentapi.entity.Student;
import com.example.studentapi.repository.StudentRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "http://localhost:4200") // Allow Angular frontend
public class StudentController {
    
    @Autowired
    private StudentRepository repo;
    
    // GET all students
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        List<Student> students = repo.findAll();
        return ResponseEntity.ok(students);
    }
    
    // GET student by ID
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable String id) {
        Optional<Student> student = repo.findById(id);
        return student.map(ResponseEntity::ok)
                     .orElse(ResponseEntity.notFound().build());
    }
    
    // POST create new student - ADMIN only
    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<?> createStudent(@Valid @RequestBody Student student) {
        // Validate age (must be at least 20 years old)
        if (student.getAge() < 20) {
            return ResponseEntity.badRequest()
                    .body("Student must be at least 20 years old");
        }
        
        Student saved = repo.save(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
    
    // PUT update student - ADMIN only
    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<?> updateStudent(@PathVariable String id, 
                                          @Valid @RequestBody Student student) {
        // Validate age (must be at least 20 years old)
        if (student.getAge() < 20) {
            return ResponseEntity.badRequest()
                    .body("Student must be at least 20 years old");
        }
        
        if (!repo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        
        student.setId(id);
        Student updated = repo.save(student);
        return ResponseEntity.ok(updated);
    }
    
    // DELETE student - ADMIN only
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<Void> deleteStudent(@PathVariable String id) {
        if (!repo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}


