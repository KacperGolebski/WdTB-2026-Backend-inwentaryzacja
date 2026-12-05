package pl.wsb.inwentaryzacja.inventory.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.inwentaryzacja.inventory.entity.InventoryCheck;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P1InventoryCheckRepositoryTest {

    @Autowired
    private InventoryCheckRepository inventoryChecks;

    @Test
    @DisplayName("P1 Inwentaryzacje pracowników działu IT od najnowszej")
    void p1FindChecksByDepartment() {
        List<InventoryCheck> checks = inventoryChecks.findByCheckedBy_DepartmentOrderByCheckedOnDesc("IT");

        assertThat(checks)
                .extracting(InventoryCheck::getReferenceNumber)
                .containsExactly("INV-2026-003", "INV-2026-001");
    }
}
