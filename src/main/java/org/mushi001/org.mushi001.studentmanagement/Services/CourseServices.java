package org.mushi001.studentmanagement.Services;

import entities.Course;
import org.mushi001.studentmanagement.Repositories.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class CourseServices {
    private CourseRepository repo;
    @Autowired
    public CourseServices(CourseRepository repo) {
        this.repo = repo;
    }

    public Course addCourse(Course course){
        return repo.save(course);
    }
    public Course findCourseById(int id){
        return repo.findCourseById(id);
    }
    public Course findCourseByName(String name){
        return (Course) repo.findCourseByName(name);
    }

    public void deleteCourseByName(String name){
        repo.deleteCourseByName(name);
    }

}
