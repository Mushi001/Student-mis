package entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import org.mushi001.studentmanagement.Enums.RoleType;

/**
 * Represents an Admin entity in the student management system.
 * <p>
 * This class is mapped to the {@code admin} table in the database and stores
 * authentication and authorization information for administrators.
 * </p>
 * {@link org.mushi001.studentmanagement.Entities.Student}  Student entity
 */
@Entity
@Table(name = "admin")
public class Admin {

    /**
     * Unique identifier for the admin.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    /**
     * Full name of the admin.
     */
    @Column(nullable = false)
    private String name;

    /**
     * Email address of the admin. Must be unique.
     */
    @Column(nullable = false, unique = true)
    private String email;

    /**
     * Encrypted password for the admin.
     * This field is ignored during JSON serialization.
     */
    @Column(nullable = false)
    @JsonIgnore
    private String password;

    /**
     * Role assigned to the admin.
     */
    @Enumerated(EnumType.STRING)
    private RoleType role;

    /**
     * Default constructor required by JPA.
     */
    public Admin() {
    }

    /**
     * Sets the admin ID.
     *
     * @param id the unique identifier of the admin
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Sets the admin name.
     *
     * @param name the full name of the admin
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Sets the admin email address.
     *
     * @param email the email of the admin
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Sets the admin password.
     *
     * @param password the encrypted password of the admin
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * Sets the role of the admin.
     *
     * @param role the role assigned to the admin
     */
    public void setRole(RoleType role) {
        this.role = role;
    }

    /**
     * Returns the admin ID.
     *
     * @return the admin ID
     */
    public int getId() {
        return id;
    }

    /**
     * Returns the admin name.
     *
     * @return the admin name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the admin email.
     *
     * @return the admin email
     */
    public String getEmail() {
        return email;
    }

    /**
     * Returns the admin password.
     *
     * @return the admin password
     */
    public String getPassword() {
        return password;
    }

    /**
     * Returns the admin role.
     *
     * @return the admin role
     */
    public RoleType getRole() {
        return role;
    }
}
