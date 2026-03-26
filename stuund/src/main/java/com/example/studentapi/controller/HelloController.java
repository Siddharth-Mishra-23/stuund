package com.example.studentapi.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import com.example.studentapi.entity.Student;
import com.example.studentapi.service.StudentService;
import org.springframework.http.ResponseEntity;

import java.util.List;

@RestController
public class HelloController
{
    @Autowired
    private StudentService service;

    @PostMapping("/student")
    public ResponseEntity<Student> addStudent(@RequestBody Student student)
    {
        return ResponseEntity.status(201).body(service.addStudent(student));
    }
    @GetMapping("/students")
    public ResponseEntity<List<Student>> getAllStudents(){
        return ResponseEntity.ok(service.getAllStudents());
    }

    @GetMapping("/student/{id}")
    public ResponseEntity<Student> findById(@PathVariable int id) {
        Student student = service.findById(id);
        if (student == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(student);
    }

    @DeleteMapping("/student/{id}")
    public ResponseEntity<String> deletebyid(@PathVariable int id)
    {
        if(service.deletebyid(id)==1)
        return ResponseEntity.ok("DELETED SUCCESSFULLY !!!");
        return ResponseEntity.status(404).body("Student not found");
    }

    @PutMapping("/student/{id}")
    public ResponseEntity<Student> updateid(@PathVariable int id, @RequestBody Student student) {
        Student updated = service.updateid(id, student);
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }
}