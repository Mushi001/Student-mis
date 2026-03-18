package controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import dtos.StudentDTO;
import entities.Student;
import org.mushi001.studentmanagement.Enums.RoleType;
import org.mushi001.studentmanagement.Services.StudentServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {
   private final StudentServices studentServ;
   @Autowired
   public StudentController(StudentServices studentServ){
       this.studentServ = studentServ;
   }
   @Operation(summary = "Create and add a new student ")
   @ApiResponses({
           @ApiResponse(responseCode = "201", description = "Admin added succesfully"),
           @ApiResponse(responseCode = "500", description = "Internal server error")
   }
   )
   //@PreAuthorize("hasRole('ADMIN')")
   @PostMapping("/create")
    public ResponseEntity<?> addStudent(@Valid @RequestBody StudentDTO studentDTO){
       try {
           Student student = new Student();
           student.setEmail(studentDTO.getEmail());
           student.setPassword(studentDTO.getPassword());
           student.setName(studentDTO.getName());
           student.setRole(RoleType.STUDENT);
           studentServ.addStudent(student);
           return ResponseEntity.status(HttpStatus.CREATED).body(student);
       } catch (RuntimeException e) {
           return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
       }
    }

   @Operation(summary = "Get all students ")
   @ApiResponses({
           @ApiResponse(responseCode = "200",description = "Students found"),
           @ApiResponse(responseCode = "404",description = "Students not found")
   })
  // @PreAuthorize("hasRole('TEACHER')")
   @GetMapping("/allStudents")
    public ResponseEntity<List<Student>> getAllStudents(){
       List<Student> students = studentServ.findAllStudents();
       return ResponseEntity.status(HttpStatus.OK).body(students);
   }


   @GetMapping("/std/{id}")
    public ResponseEntity<?> getStudentById(@PathVariable int id){
       Student student= studentServ.findStudentById(id);
       if(student== null)return ResponseEntity.notFound().build();
       return ResponseEntity.status(HttpStatus.OK).body(student);
   }
   @PreAuthorize("hasRole('ADMIN')")
   @DeleteMapping("/deleteStudent")
    public ResponseEntity<?> removeStudent(@Valid @RequestBody StudentDTO studentDto){
       Student student = studentServ.findStudentByEmail(studentDto.getEmail());
       if(student != null){
           studentServ.deleteStudentByEmail(studentDto.getEmail());
           return ResponseEntity.status(HttpStatus.OK).body(student);
       }
       return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Student not found");
   }
    @GetMapping("/{name}")
    public ResponseEntity<?> getStudentByName(@PathVariable String name){
       Student student = studentServ.findStudentByName(name);
       if(student != null){
           studentServ.deleteStudentByName(student.getName());
           return ResponseEntity.status(HttpStatus.OK).body("Student" + name +"deleted successfully" );
       }
       return ResponseEntity.status(HttpStatus.NOT_FOUND).body(name+  " Student not found");
    }
    @GetMapping("/email")
    public ResponseEntity<?> getStudentByEmail(@RequestParam String email){
       Student student = studentServ.findStudentByEmail(email);
       if(student != null){
           return  ResponseEntity.status(HttpStatus.OK).body(student);
       }
       return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Student not found");
    }

}
