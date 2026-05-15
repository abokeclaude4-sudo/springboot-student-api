package com.aboke.student_api;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class StudentController {

    List<Student> students = new ArrayList<>();

    public StudentController() {
        students.add(new Student(1, "Claude", "Java"));
        students.add(new Student(2, "John", "Spring Boot"));
        students.add(new Student(3, "Mary", "Microservices"));
    }

    @GetMapping("/students")
    public List<Student> getStudents() {
        return students;
    }

    @GetMapping("/students/{id}")
    public Student getStudentById(@PathVariable int id) {

        return students.stream()
                .filter(student -> student.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @PostMapping("/students")
    public Student addStudent(@RequestBody Student student) {

        students.add(student);

        return student;
    }

       @DeleteMapping("/students/{id}")
        public String deleteStudent(@PathVariable int id) {

    students.removeIf(student -> student.getId() == id);

    return "Student deleted successfully";
  } 

    @PutMapping("/students/{id}")
    public Student updateStudent(@PathVariable int id, @RequestBody Student updatedStudent) {

    for (Student student : students) {
        if (student.getId() == id) {
            student.setName(updatedStudent.getName());
            student.setCourse(updatedStudent.getCourse());
            return student;
        }
    }

    return null;
  } 
} 

    
