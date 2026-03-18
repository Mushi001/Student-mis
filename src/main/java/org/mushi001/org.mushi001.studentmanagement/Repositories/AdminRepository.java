package org.mushi001.studentmanagement.Repositories;

import entities.Admin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdminRepository extends JpaRepository<Admin,Integer> {
    public Admin save(Admin admin);
    public Admin findByName(String name);
    public Admin findById(int id);
    public Admin findByEmail(String email);
    public Admin findByPassword(String password);
    public void deleteByName(String name);
    public void deleteByEmail(String email);
}
