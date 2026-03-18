package entities;

import entities.Student;

import entities.Enrollment;

import entities.Teacher;

import jakarta.persistence.*;



import java.util.ArrayList;

import java.util.List;



@Entity

public class Course {

    @Id

    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private int id;

    private String name;

    @ManyToMany

    @JoinTable(

            name = "course_teacher",

            joinColumns = @JoinColumn(name = "course_id"),

            inverseJoinColumns = @JoinColumn(name = "teacher_id")

    )

    private List<Teacher> teachers = new ArrayList<>();

    @OneToMany(mappedBy="course",cascade=CascadeType.ALL, orphanRemoval=true)

    private List<Enrollment> enrollment;

    public Course() {}



    public int getId() {

        return id;

    }



    public String getName() {

        return name;

    }



    public List<Teacher> getTeachers() {

        return teachers;

    }



    public List<org.mushi001.studentmanagement.Entities.Enrollment> getEnrollment() {

        return enrollment;

    }



    public void setId(int id) {

        this.id = id;

    }



    public void setName(String name) {

        this.name = name;

    }



    public void setTeachers(List<Teacher> teachers) {

        this.teachers = teachers;

    }



    public void setEnrollment(List<Enrollment> enrollment) {

        this.enrollment = enrollment;

    }

}

