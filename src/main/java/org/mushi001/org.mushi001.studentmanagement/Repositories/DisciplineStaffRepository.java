package org.mushi001.studentmanagement.Repositories;

import entities.Discipline_staff;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DisciplineStaffRepository extends JpaRepository<Discipline_staff, Integer> {
    public Discipline_staff findDiscipline_staffByName(String name);
    public Discipline_staff findDiscipline_staffByEmail(String email);
    public Discipline_staff findDiscipline_staffById(int id);
    public Discipline_staff save(Discipline_staff discipline_staff);
    public void deleteDiscipline_staffByName(String name);
    public void deleteDiscipline_staffByEmail(String email);

}
