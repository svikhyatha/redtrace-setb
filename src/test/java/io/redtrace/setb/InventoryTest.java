package io.redtrace.setb;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class InventoryTest {

    @Test
    void tracksQuantities() {
        Inventory inv = new Inventory();
        inv.add("bolt", 4);
        inv.add("bolt", 3);
        assertEquals(7, inv.quantity("bolt"));
    }

    @Test
    void unknownSkuIsZero() {
        Inventory inv = new Inventory();
        assertEquals(0, inv.quantity("nut"));
        assertFalse(inv.has("nut"));
    }

    @Test
    void hasStockedSku() {
        Inventory inv = new Inventory();
        inv.add("washer", 1);
        assertTrue(inv.has("washer"));
    }
}
