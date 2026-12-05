package pl.wsb.inwentaryzacja.equipment.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.inwentaryzacja.equipment.entity.Equipment;

import java.time.LocalDate;
import java.util.List;

public interface EquipmentRepository extends JpaRepository<Equipment, Long> {

    @Query("""
            select distinct e
            from EquipmentAssignment a
            join a.equipment e
            where a.assignedOn between :fromDate and :toDate
            """)
    List<Equipment> findAssignedBetween(@Param("fromDate") LocalDate fromDate,
                                        @Param("toDate") LocalDate toDate);
}
