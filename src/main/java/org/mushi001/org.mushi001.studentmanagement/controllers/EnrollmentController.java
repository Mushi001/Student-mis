package org.mushi001.studentmanagement.Controllers;

import entities.Enrollment;
import org.mushi001.studentmanagement.Services.EnrollmentServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/enrollment")
public class EnrollmentController {
    private EnrollmentServices enrollServ;
    @Autowired
    public EnrollmentController(EnrollmentServices enrollServ){
        this.enrollServ = enrollServ;
    }
    @PostMapping("/enrollment")
    public void createEnrollment(@RequestBody Enrollment enrollment){
        enrollServ.AddEnrollment(enrollment);
    }

}
