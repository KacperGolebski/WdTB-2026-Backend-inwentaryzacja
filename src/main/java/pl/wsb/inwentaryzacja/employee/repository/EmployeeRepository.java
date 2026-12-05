package pl.wsb.inwentaryzacja.employee.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.inwentaryzacja.employee.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
