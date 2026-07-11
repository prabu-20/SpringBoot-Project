package com.example.studentdb.Service;

import com.example.studentdb.Entity.Student;
import com.example.studentdb.Repository.StudentRepositery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    @Autowired
    StudentRepositery repo;
    public List<Student> getAllStudents(){
        return repo.findAll();
    }

    public Student saveStudent(Student student){
        return repo.save(student);
    }
    public Student updateStudent(Student student){
        return repo.save(student);
    }
    public void deleteStudent(int id){
        repo.deleteById(id);
    }
}
