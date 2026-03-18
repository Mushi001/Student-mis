package org.mushi001.studentmanagement.Repositories;

import entities.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {
    public Student save(Student student);
    public List<Student> findByName(String name);
    public Student findById(int id);
    public Student findByEmail(String email);
    public void deleteById(Integer id);
    public void  deleteByName(String name);
    public void deleteByEmail(String email);
    public List<Student> findAll();


}
