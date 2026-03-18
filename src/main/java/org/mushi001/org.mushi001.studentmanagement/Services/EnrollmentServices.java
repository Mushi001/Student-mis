package org.mushi001.studentmanagement.Services;

import entities.Course;
import entities.Enrollment;
import entities.Student;
import org.mushi001.studentmanagement.Repositories.EnrollmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class EnrollmentServices {
    private EnrollmentRepository repo;
    @Autowired
    public EnrollmentServices(EnrollmentRepository repo) {
        this.repo = repo;
    }

    public void AddEnrollment(Enrollment enrollment){
        this.repo.save(enrollment);
    }
    public Enrollment getEnrollmentByCourse(Course course){
        return this.repo.findByCourse(course);
    }
    public List<Enrollment> getEnrollmentByStudent(Student student){
        return this.repo.findEnrollmentByStudent(student);
    }
    public List<Enrollment> getEnrollmentByStudentId(Integer id){
        return this.repo.findEnrollmentByStudentId(id);
    }
    public List<Enrollment> getEnrollmentByCourseId(Integer id){
        return this.repo.findEnrollmentByCourseId(id);
    }
    public Optional<Enrollment> getEnrollmentByStudentAndCourse(Student student, Course course){
        return repo.findEnrollmentByStudentAndCourse(student,course);
    }
    public void deleteEnrollmentByStudentAndCourse(Student student, Course course){
        repo.deleteEnrollmentByStudentAndCourse(student,course);
    }
    public boolean findEnrollmentByStudentAndCourse(Student student, Course course){
        return repo.existsByStudentAndCourse(student,course);
    }
    public Double findAverage(Course course){
        return repo.findAverageMarksByCourse(course);
    }
}
