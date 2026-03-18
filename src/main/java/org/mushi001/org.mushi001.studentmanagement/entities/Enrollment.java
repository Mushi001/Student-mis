package entities;
import entities.Course;
import entities.Student;

import jakarta.persistence.*;

/**
 * Represents an Enrollment entity that links a Student to a Course
 * and stores the student's marks for that course.
 */
@Entity
@Table(name = "enrollment")
public class Enrollment {

    /**
     * Unique identifier for the enrollment record.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    /**
     * Student associated with this enrollment.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    /**
     * Course associated with this enrollment.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id", nullable = false)
    private Course course;

    /**
     * Marks obtained by the student in the course.
     */
    @Column(nullable = false)
    private Double marks;

    /**
     * Default constructor required by JPA.
     */
    public Enrollment() {
    }

    /**
     * Returns the enrollment ID.
     *
     * @return enrollment id
     */
    public int getId() {
        return id;
    }

    /**
     * Sets the enrollment ID.
     *
     * @param id enrollment id
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Returns the student for this enrollment.
     *
     * @return student
     */
    public Student getStudent() {
        return student;
    }

    /**
     * Sets the student for this enrollment.
     *
     * @param student student entity
     */
    public void setStudent(Student student) {
        this.student = student;
    }

    /**
     * Returns the course for this enrollment.
     *
     * @return course
     */
    public Course getCourse() {
        return course;
    }

    /**
     * Sets the course for this enrollment.
     *
     * @param course course entity
     */
    public void setCourse(Course course) {
        this.course = course;
    }

    /**
     * Returns the marks for this enrollment.
     *
     * @return marks
     */
    public Double getMarks() {
        return marks;
    }

    /**
     * Sets the marks for this enrollment.
     *
     * @param marks marks value
     */
    public void setMarks(Double marks) {
        this.marks = marks;
    }
}
