package org.mushi001.studentmanagement.Repositories;

import entities.Course;
import entities.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface TeacherRepository extends JpaRepository<Teacher, Integer> {
    public Teacher save(Teacher teacher);
    public Teacher findByName(String name);
    public List<Teacher> findTeacherByEmail(String email);
    public void deleteTeacherByName(String name);
    public void deleteTeacherByEmail(String email);

}
