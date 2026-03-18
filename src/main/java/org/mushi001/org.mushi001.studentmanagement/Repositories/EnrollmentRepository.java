package org.mushi001.studentmanagement.Repositories;

import entities.Course;
import entities.Enrollment;
import entities.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EnrollmentRepository extends JpaRepository <Enrollment, Integer> {
    public Enrollment save(Enrollment e);
    public Enrollment findByCourse(Course course);
    List<Enrollment> findEnrollmentByStudent(Student student);
    List<Enrollment> findEnrollmentByStudentId(Integer studentId);
    List<Enrollment> findEnrollmentByCourseId(Integer courseId);
    Optional<Enrollment> findEnrollmentByStudentAndCourse(Student student, Course course);
    void deleteEnrollmentByStudentAndCourse(Student student, Course course);
    boolean existsByStudentAndCourse(Student student, Course course);
    @Query("SELECT AVG(e.marks) FROM Enrollment e WHERE e.course = :course")
    Double findAverageMarksByCourse(@Param("course") Course course);

}
