package org.mushi001.studentmanagement.Repositories;

import entities.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course,Integer> {
    public Course save(Course course);
    public Course findCourseById(int id);
    public List<Course> findCourseByName(String name);
    public void deleteCourseByName(String name);

}
