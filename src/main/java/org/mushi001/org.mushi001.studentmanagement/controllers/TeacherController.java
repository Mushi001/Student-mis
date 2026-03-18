package org.mushi001.studentmanagement.Controllers;

import entities.Teacher;
import org.mushi001.studentmanagement.Services.TeacherServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/teacher")
public class TeacherController {
    private TeacherServices teacherServ;
    @Autowired
    public TeacherController(TeacherServices teacherServ){
        this.teacherServ = teacherServ;
    }
    @GetMapping("/teacher/by-name/{name}")
    public Teacher GetTeacherByName(@PathVariable String name){
        return teacherServ.findTeacherByName(name);
    }
    @GetMapping("/teacher/by-email/{email}")
    public Teacher GetTeacherByEmail(@PathVariable String email){
        return teacherServ.findTeacherByEmail(email);
    }
    @DeleteMapping("/teacher/by-email/{email}")
    public void deleteTeacherByEmail(@PathVariable String email){
        teacherServ.deleteTeacherByEmail(email);
    }
    @DeleteMapping("/teacher/by-name/{name}")
    public void deleteTeacherByName(@PathVariable String name){
        teacherServ.deleteTeacherByName(name);
    }

}
