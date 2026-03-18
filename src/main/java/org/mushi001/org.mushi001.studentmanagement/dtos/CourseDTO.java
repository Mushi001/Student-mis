package dtos;

import jakarta.validation.constraints.*;
import java.util.List;

public class CourseDTO {

    @Positive(message = "Course id must be positive")
    private Integer id;

    @NotBlank(message = "Course name is required")
    @Size(min = 3, max = 100, message = "Course name must be between 3 and 100 characters")
    @Pattern(
            regexp = "^[A-Za-z0-9 .,_-]+$",
            message = "Course name contains invalid characters"
    )
    private String name;

    @NotNull(message = "Teachers list cannot be null")
    @Size(min = 1, max = 20, message = "Course must have between 1 and 20 teachers")
    private List<
            @NotNull(message = "Teacher id cannot be null")
            @Positive(message = "Teacher id must be positive")
                    Integer
            > teacherIds;

    @NotNull(message = "Enrollment list cannot be null")
    @Size(max = 200, message = "Course cannot have more than 200 enrollments")
    private List<
            @NotNull(message = "Enrollment id cannot be null")
            @Positive(message = "Enrollment id must be positive")
                    Integer
            > enrollmentIds;

    // ===== Constructors =====
    public CourseDTO() {}

    // ===== Getters & Setters =====

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Integer> getTeacherIds() {
        return teacherIds;
    }

    public void setTeacherIds(List<Integer> teacherIds) {
        this.teacherIds = teacherIds;
    }

    public List<Integer> getEnrollmentIds() {
        return enrollmentIds;
    }

    public void setEnrollmentIds(List<Integer> enrollmentIds) {
        this.enrollmentIds = enrollmentIds;
    }
}
