package dtos;

import jakarta.validation.constraints.*;

public class LoginDTO {
    @NotBlank(message = "Email should not be blank")
    @Email(message = "Invalid email format")
    private String email;

    @NotBlank(message = "Password should not be blank")
    @Size(min = 8, max = 15, message = "Password length should be between 8 and 15 characters")
    private String password;

    public LoginDTO() {}
    public LoginDTO(String email, String password) {
        this.email = email;
        this.password = password;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }

}
