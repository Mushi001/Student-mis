package entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import org.mushi001.studentmanagement.Enums.RoleType;
import entities.Teacher;
import entities.Enrollment;
import entities.Course;

import java.util.List;

/**
 * Represents a Student entity in the student management system.
 * <p>
 * This class is mapped to the {@code students} table and contains personal,
 * authentication, and relationship information for a student.
 * </p>
 */
@Entity
@Table(name = "students")
public class Student {

    /**
     * Unique identifier for the student.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    /**
     * Email address of the student. Must be unique.
     */
    @Column(unique = true, nullable = false)
    private String email;

    /**
     * Full name of the student.
     */
    @Column(nullable = false)
    private String name;

    /**
     * Encrypted password of the student.
     * This field is ignored during JSON serialization.
     */
    @Column(nullable = false)
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password;

    /**
     * Role assigned to the student.
     */
    @Enumerated(EnumType.STRING)
    private RoleType role;

    /**
     * Courses registered by the student.
     */
    @ManyToMany
    @JoinTable(
            name = "student_courses",
            joinColumns = @JoinColumn(name = "student_id"),
            inverseJoinColumns = @JoinColumn(name = "course_id")
    )
    private List<Course> courses;

    /**
     * Teachers associated with the student.
     */
    @ManyToMany
    @JoinTable(
            name = "student_teacher",
            joinColumns = @JoinColumn(name = "student_id"),
            inverseJoinColumns = @JoinColumn(name = "teacher_id")
    )
    private List<Teacher> teachers;

    /**
     * Enrollment records for the student.
     */
    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Enrollment> enrollments;

    /**
     * Default constructor required by JPA.
     */
    public Student() {}

    /**
     * Returns the student's ID.
     *
     * @return the student ID
     */
    public int getId() {
        return id;
    }

    /**
     * Sets the student's ID.
     *
     * @param id the student ID
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Returns the student's email.
     *
     * @return the student email
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the student's email.
     *
     * @param email the student email
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Returns the student's name.
     *
     * @return the student name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the student's name.
     *
     * @param name the student name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns the student's password.
     *
     * @return the encrypted password
     */
    public String getPassword() {
        return password;
    }

    /**
     * Sets the student's password.
     *
     * @param password the encrypted password
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * Returns the student's role.
     *
     * @return the student role
     */
    public RoleType getRole() {
        return role;
    }

    /**
     * Sets the student's role.
     *
     * @param role the role assigned to the student
     */
    public void setRole(RoleType role) {
        this.role = role;
    }

    /**
     * Returns the student's enrollments.
     *
     * @return list of enrollments
     */
    public List<Enrollment> getEnrollments() {
        return enrollments;
    }

    /**
     * Sets the student's enrollments.
     *
     * @param enrollments list of enrollments
     */
    public void setEnrollments(List<Enrollment> enrollments) {
        this.enrollments = enrollments;
    }

    /**
     * Returns the courses registered by the student.
     *
     * @return list of courses
     */
    public List<Course> getCourses() {
        return courses;
    }

    /**
     * Sets the courses for the student.
     *
     * @param courses list of courses
     */
    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    /**
     * Returns the teachers associated with the student.
     *
     * @return list of teachers
     */
    public List<Teacher> getTeachers() {
        return teachers;
    }

    /**
     * Sets the teachers for the student.
     *
     * @param teachers list of teachers
     */
    public void setTeachers(List<Teacher> teachers) {
        this.teachers = teachers;
    }
}
