package org.mushi001.studentmanagement.Services;

import entities.Teacher;
import entities.Course;
import org.mushi001.studentmanagement.Repositories.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class TeacherServices {
    private TeacherRepository repo;
    @Autowired
    public TeacherServices(TeacherRepository repo) {
        this.repo = repo;
    }

    public Teacher save(Teacher teacher){
        return repo.save(teacher);
    }
    public Teacher findTeacherByName(String name){
        return repo.findByName(name);
    }
    public Teacher findTeacherByEmail(String email){
        return (Teacher) repo.findTeacherByEmail(email);
    }
    public void deleteTeacherByName(String name){
        repo.deleteTeacherByName(name);
    }
    public void deleteTeacherByEmail(String email){
        repo.deleteTeacherByEmail(email);
    }
}
