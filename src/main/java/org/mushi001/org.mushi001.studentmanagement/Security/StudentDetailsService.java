package org.mushi001.studentmanagement.Security;

import entities.Student;
import org.mushi001.studentmanagement.Services.StudentServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentDetailsService implements UserDetailsService {
   private StudentServices stdServ;
   @Autowired
   public StudentDetailsService(StudentServices stdServ){
       this.stdServ = stdServ;
   }
   @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException{
       Student student = stdServ.findStudentByEmail(email);
       if(student == null){
           throw new UsernameNotFoundException("Username not found"+email);
       }
       return new org.springframework.security.core.userdetails.User(
               student.getEmail(),
               student.getPassword(),
               List.of(new SimpleGrantedAuthority("ROLE_"+student.getRole()))
       );
   }
}
