package com.example.demo.Service;

import com.example.demo.Entity.Student;
import com.example.demo.Repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    StudentRepository repo;

    // CREATE
    public Student saveStudent(Student student) {
        return repo.save(student);
    }

    // READ ALL
    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    // READ BY ID
    public Student getStudentById(int id) {
        return repo.findById(id).orElse(null);
    }

    // UPDATE
    public Student updateStudent(int id, Student student) {

        Student oldStudent = repo.findById(id).orElse(null);

        if(oldStudent != null) {
            oldStudent.setName(student.getName());
            oldStudent.setDepartment(student.getDepartment());
            oldStudent.setAge(student.getAge());

            return repo.save(oldStudent);
        }

        return null;
    }

    // DELETE
    public String deleteStudent(int id) {

        repo.deleteById(id);

        return "Student Deleted Successfully";
    }
}