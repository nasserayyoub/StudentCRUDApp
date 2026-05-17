package com.nasser.studentcrudapp.repository;

import com.nasser.studentcrudapp.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {

}