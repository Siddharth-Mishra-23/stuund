package com.example.studentapi.service;

import com.example.studentapi.exception.GlobalExceptionHandler;
import com.example.studentapi.exception.StudentNotFoundException;
import com.example.studentapi.entity.Student;
import com.example.studentapi.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

@Service
public class StudentService{
    @Autowired
    private StudentRepository repo;

    public Student addStudent(Student student)
    {
        return repo.save(student);
    }
    public Student updateid(int id,Student student)
    {
        Student ex=repo.findById(id).orElseThrow(()-> new StudentNotFoundException("Student not found"));
        if(ex!=null)
        {
            ex.setName(student.getName());
            ex.setEmail(student.getEmail());
            return repo.save(ex);
        }
        return null;
    }
    public int deletebyid(int id)
    {
        if(repo.existsById(id)) {
        repo.deleteById(id);
        return 1;
        }
        return 0;
    }
    public Student findById( int id)
    {
        return repo.findById(id).orElseThrow(()-> new StudentNotFoundException("Student not found with id "+id));
    }
    public List<Student> getAllStudents(){
        return repo.findAll();
    }
}