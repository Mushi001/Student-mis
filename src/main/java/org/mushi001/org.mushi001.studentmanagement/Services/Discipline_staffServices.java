package org.mushi001.studentmanagement.Services;

import entities.Discipline_staff;
import org.mushi001.studentmanagement.Repositories.DisciplineStaffRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class Discipline_staffServices {
    private DisciplineStaffRepository repo;
    @Autowired
    public Discipline_staffServices(DisciplineStaffRepository repo) {
        this.repo = repo;
    }
    public Discipline_staff addMember(Discipline_staff discipline_staff){
        return repo.save(discipline_staff);
    }
    public Discipline_staff getDiscipline_staffByName(String name){
        return repo.findDiscipline_staffByName(name);
    }
    public Discipline_staff getDiscipline_staffById(int id){
       return repo.findDiscipline_staffById(id);
    }
    public Discipline_staff getDiscipline_staffByEmail(String email){
        return repo.findDiscipline_staffByEmail(email);
    }
    public void deleteDiscipline_staffByName(String name){
        repo.deleteDiscipline_staffByName(name);
    }
    public void deleteDiscipline_staffByEmail(String email){
        repo.deleteDiscipline_staffByEmail(email);
    }



}
