package Services;

import entities.Admin;
import org.mushi001.studentmanagement.Repositories.AdminRepository;
import dtos.AdminDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class AdminServices {
   private AdminRepository repo;
   @Autowired
    public AdminServices(AdminRepository repo){
       this.repo = repo;
   }
   public void saveAdmin(Admin admin){
       repo.save(admin);
   }
   public Admin findAdminByName(String name){
       return (Admin) repo.findByName(name);
   }
   public Admin findAdminById(int id){
       return (Admin) repo.findById(id);
   }
   public Admin findAdminByEmail(String email){
       return (Admin) repo.findByEmail(email);
   }
   public Admin findAdminByPassword(String password){
       return (Admin) repo.findByPassword(password);
   }
   public void deleteAdminByName(String name){
       repo.deleteByName(name);
   }
   public void deleteAdminByEmail(String email){
       repo.deleteByEmail(email);
   }
}
