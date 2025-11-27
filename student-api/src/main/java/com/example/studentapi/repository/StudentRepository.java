package com.example.studentapi.repository;

import com.example.studentapi.entity.Student;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends MongoRepository<Student, String> {
    // MongoDB automatically provides CRUD operations
    // You can add custom query methods here if needed
}


