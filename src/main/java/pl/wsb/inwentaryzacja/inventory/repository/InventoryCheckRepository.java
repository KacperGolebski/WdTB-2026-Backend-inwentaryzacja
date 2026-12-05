package pl.wsb.inwentaryzacja.inventory.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.inwentaryzacja.inventory.entity.InventoryCheck;

import java.util.List;

public interface InventoryCheckRepository extends JpaRepository<InventoryCheck, Long> {

    List<InventoryCheck> findByCheckedBy_DepartmentOrderByCheckedOnDesc(String department);
}
