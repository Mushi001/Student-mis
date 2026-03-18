package org.mushi001.studentmanagement.Services;

import entities.Course;
import entities.Student;
import entities.Teacher;
import org.mushi001.studentmanagement.Repositories.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class StudentServices {
    private StudentRepository repo;
    @Autowired
    public StudentServices(StudentRepository repo) {
        this.repo = repo;
    }
    public void addStudent(Student student){
        try {
            repo.save(student);
        } catch (Exception e) {
            throw new RuntimeException("Failed to add student: " + e.getMessage(), e);
        }
    }
    public List<Student> findAllStudents(){
            return repo.findAll();
    }
    public Student findStudentById(int id){
            return repo.findById(id);
    }
    public Student findStudentByName(String name){
            return (Student) repo.findByName(name);
    }
    public Student findStudentByEmail(String email){
        return (Student) repo.findByEmail(email);
    }

    public void deleteStudentByName(String name){
        repo.deleteByName(name);
    }
    public void deleteStudentByEmail(String email){
        repo.deleteByEmail(email);
    }

}
