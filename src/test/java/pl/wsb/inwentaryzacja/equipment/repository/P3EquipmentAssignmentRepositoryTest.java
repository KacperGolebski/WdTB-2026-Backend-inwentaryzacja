package pl.wsb.inwentaryzacja.equipment.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;

@DataJpaTest
class P3EquipmentAssignmentRepositoryTest {

    @Autowired
    private EquipmentAssignmentRepository equipmentAssignments;

    @Test
    @Sql("/sql/p3.sql")
    @DisplayName("P3 Ile przypisań sprzętu ma każdy dział?")
    void p3CountAssignmentsByDepartment() {
        List<DepartmentAssignmentCount> counts = equipmentAssignments.countAssignmentsByDepartment();

        assertThat(counts)
                .extracting(DepartmentAssignmentCount::getDepartment,
                        DepartmentAssignmentCount::getAssignmentCount)
                .containsExactly(
                        tuple("Administracja", 3L),
                        tuple("IT", 1L),
                        tuple("Księgowość", 0L));
    }
}
