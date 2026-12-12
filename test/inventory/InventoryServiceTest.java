package inventory;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class InventoryServiceTest {
    private InventoryService service;

    @BeforeEach
    void setUp() {
        service = new InventoryService();
        service.addProduct("TV-101", 3);
    }

    @Test
    void reserveStock_validAmount_reducesAvailableStock() {
        service.reserveStock("TV-101", 1);
        assertEquals(2, service.getAvailableStock("TV-101"));
    }

    @Test
    void reserveStock_exactRemainingAmount_reducesStockToZero() {
        service.reserveStock("TV-101", 3);
        assertEquals(0, service.getAvailableStock("TV-101"));
    }

    @Test
    void reserveStock_nullOrBlankId_throwsProductNotFoundException() {
        assertThrows(ProductNotFoundException.class, () -> service.reserveStock(null, 3));
        assertThrows(ProductNotFoundException.class, () -> service.reserveStock(" ", 3));
    }

    @Test
    void addProduct_duplicateId_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> service.addProduct("TV-101", 3));
    }

    @Test
    void reserveStock_moreThanAvailable_throwsInsufficientStockException() {
        assertThrows(InsufficientStockException.class, () -> service.reserveStock("TV-101", 4));
    }

    @Test
    void restock_validAmount_increasesAvailableStock() {
        service.restock("TV-101", 5);
        assertEquals(8, service.getAvailableStock("TV-101"));
    }

    @Test
    void reserveStock_negativeAmount_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.reserveStock("TV-101", -2);
        });
    }

    @Test
    void reserveStock_zeroAmount_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.reserveStock("TV-101", 0);
        });
    }

    @Test
    void getAvailableStock_unknownProduct_throwProductNotFound() {
        assertThrows(ProductNotFoundException.class, () -> {
            service.getAvailableStock("TVS-Raider-2026");
        });
    }
}