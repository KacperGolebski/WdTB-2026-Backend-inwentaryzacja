package pl.wsb.inwentaryzacja.equipment.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.inwentaryzacja.equipment.entity.Equipment;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P2EquipmentRepositoryTest {

    @Autowired
    private EquipmentRepository equipmentRepository;

    @Test
    @DisplayName("P2 Jaki sprzęt przypisano pracownikom między podanymi datami?")
    void p2FindUniqueEquipmentAssignedInPeriod() {
        List<Equipment> equipment = equipmentRepository.findAssignedBetween(
                LocalDate.of(2026, 9, 1), LocalDate.of(2026, 10, 5));

        assertThat(equipment)
                .extracting(Equipment::getInventoryNumber)
                .containsExactlyInAnyOrder("EQ-001", "EQ-002");
    }

    @Test
    @DisplayName("P2 Jaki sprzęt przypisano pracownikom danego dnia?")
    void p2FindEquipmentAssignedOnOneDay() {
        LocalDate date = LocalDate.of(2026, 9, 14);
        List<Equipment> equipment = equipmentRepository.findAssignedBetween(date, date);

        assertThat(equipment)
                .extracting(Equipment::getInventoryNumber)
                .containsExactly("EQ-002");
    }
}
