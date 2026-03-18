package dtos;

import jakarta.validation.constraints.*;
import org.hibernate.validator.constraints.UniqueElements;

public class StudentDTO {
    @NotBlank
    @Size(min = 5, max=50)
    private String name;
    @Email(message = "Invalid email format")
    @NotBlank(message = "Email should not be blank")
    @Pattern(regexp = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$",message = "Invalid email")
    private String email;
    @Size(min = 8, message = "Password should not be less than 8 characters")
    @Size(max = 15, message = "Password should not be greater than 15 characters ")
    @NotBlank(message = "Password should not be blank")
    private String password;

    private String role ="STUDENT";

    public StudentDTO() {}
    public StudentDTO(String name, String email, String password, String role) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
    }
    public StudentDTO(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
    }
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setPassword(String password) { this.password = password; }
    public void setRole(String role) { this.role = role; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public String getRole() { return role; }

}
