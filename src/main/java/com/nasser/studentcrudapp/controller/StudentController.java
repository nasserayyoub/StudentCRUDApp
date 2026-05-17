package com.nasser.studentcrudapp.controller;

import com.nasser.studentcrudapp.model.Student;
import com.nasser.studentcrudapp.repository.StudentRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentRepository repository;

    public StudentController(StudentRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    @PostMapping
    public Student addStudent(@RequestBody Student student) {
        return repository.save(student);
    }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Long id,
                                 @RequestBody Student newStudent) {

        return repository.findById(id).map(student -> {

            student.setName(newStudent.getName());
            student.setMajor(newStudent.getMajor());
            student.setGrade(newStudent.getGrade());

            return repository.save(student);

        }).orElse(null);
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) {

        repository.deleteById(id);

        return "Student deleted successfully";
    }
}