package pl.wsb.inwentaryzacja.equipment.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.inwentaryzacja.equipment.entity.EquipmentAssignment;

import java.util.List;

public interface EquipmentAssignmentRepository extends JpaRepository<EquipmentAssignment, Long> {

    List<EquipmentAssignment> findByEmployee_EmployeeNumberAndReturnedOnIsNull(String employeeNumber);

    @Query("""
            select e.department as department, count(a.id) as assignmentCount
            from Employee e
            left join EquipmentAssignment a on a.employee = e
            group by e.department
            order by count(a.id) desc, e.department asc
            """)
    List<DepartmentAssignmentCount> countAssignmentsByDepartment();
}
