package org.mushi001.studentmanagement.Security;

import entities.Admin;
import Services.AdminServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminDetailsService implements UserDetailsService {
    private AdminServices adminServ;

    @Autowired
    public AdminDetailsService(AdminServices adminServ){
        this.adminServ = adminServ;
    }
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Admin admin = adminServ.findAdminByEmail(email);
        if(admin == null){
            throw new UsernameNotFoundException("Username not found"+email);
        }
        return new org.springframework.security.core.userdetails.User(
                admin.getEmail(),
                admin.getPassword(),
                List.of(new SimpleGrantedAuthority("Role"+admin.getRole()))
        );
    }
}
