package com.example.studentdb.Repository;

import com.example.studentdb.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepositery extends JpaRepository<Student,Integer> {

}
