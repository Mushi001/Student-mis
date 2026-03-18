package controllers;

import jakarta.validation.Valid;
import dtos.AdminDTO;
import dtos.LoginDTO;
import entities.Admin;
import org.mushi001.studentmanagement.Enums.RoleType;
import org.mushi001.studentmanagement.Security.JwtService;
import Services.AdminServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@RestController
public class AdminController {

    private final BCryptPasswordEncoder passwordEncoder;
    private final AdminServices admServ;
    private final JwtService service;
    private final AuthenticationManager authenticationManager;

    @Autowired
    public AdminController(AdminServices admServ,
                           BCryptPasswordEncoder passwordEncoder,
                           JwtService service,
                           AuthenticationManager authenticationManager) {
        this.admServ = admServ;
        this.passwordEncoder = passwordEncoder;
        this.service = service;
        this.authenticationManager = authenticationManager;
    }

    // ---------------- CREATE ADMIN ----------------

    @Operation(summary = "Create a new admin")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Admin created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request data")
    })
    @PostMapping("/auth/create-admin")
    public ResponseEntity<?> createAdmin(
            @Valid @RequestBody AdminDTO request
    ) {

        Admin admin = new Admin();
        admin.setName(request.getName());
        admin.setPassword(passwordEncoder.encode(request.getPassword()));
        admin.setEmail(request.getEmail());
        admin.setRole(RoleType.ADMIN);

        admServ.saveAdmin(admin);

        return ResponseEntity.status(HttpStatus.CREATED).body(admin);
    }

    // ---------------- LOGIN ----------------

    @Operation(summary = "Login admin and generate JWT token")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Login successful"),
            @ApiResponse(responseCode = "401", description = "Invalid credentials")
    })
    @PostMapping("/auth/login")
    public ResponseEntity<?> login(
            @Valid @RequestBody LoginDTO request
    ) {

        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.getEmail(),
                            request.getPassword()
                    )
            );

            UserDetails user = (UserDetails) authentication.getPrincipal();
            String token = service.generateToken(user);

            return ResponseEntity.ok(token);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }

    // ---------------- GET BY NAME ----------------

    @Operation(summary = "Get admin by name")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Admin found"),
            @ApiResponse(responseCode = "404", description = "Admin not found")
    })
    @GetMapping("/admin/by/name/{name}")
    public ResponseEntity<?> getAdminByName(
            @Parameter(description = "Admin name", example = "Henriette")
            @PathVariable String name
    ) {

        Admin admin = admServ.findAdminByName(name);

        if (admin == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Admin not found");
        }

        return ResponseEntity.ok(admin);
    }

    // ---------------- GET BY EMAIL ----------------

    @Operation(summary = "Get admin by email")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Admin found"),
            @ApiResponse(responseCode = "404", description = "Admin not found")
    })
    @GetMapping("/admin/by-email/{email}")
    public ResponseEntity<?> getAdminByEmail(
            @Parameter(description = "Admin email", example = "admin@mail.com")
            @PathVariable String email
    ) {

        Admin admin = admServ.findAdminByEmail(email);

        if (admin == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Admin not found");
        }

        return ResponseEntity.ok(admin);
    }

    // ---------------- DELETE BY NAME ----------------

    @Operation(summary = "Delete admin by name")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Admin deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Admin not found")
    })
    @DeleteMapping("/admin/by-name/{name}")
    public ResponseEntity<?> deleteAdminByName(
            @Parameter(description = "Admin name", example = "Henriette")
            @PathVariable String name
    ) {

        Admin admin = admServ.findAdminByName(name);

        if (admin == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Admin not found");
        }

        admServ.deleteAdminByName(name);

        return ResponseEntity.ok("Admin deleted successfully");
    }

    // ---------------- DELETE BY EMAIL ----------------

    @Operation(summary = "Delete admin by email")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Admin deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Admin not found")
    })
    @DeleteMapping("/admin/by/email/{email}")
    public ResponseEntity<?> deleteAdminByEmail(
            @Parameter(description = "Admin email", example = "admin@mail.com")
            @PathVariable String email
    ) {

        Admin admin = admServ.findAdminByEmail(email);

        if (admin == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Admin not found");
        }

        admServ.deleteAdminByEmail(email);

        return ResponseEntity.ok("Admin deleted successfully");
    }
}
