package com.quantumcraft.skyteam;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class RadioTest {
    private Radio radio;
    private Airport mockAirport;

    @BeforeEach
    void setUp() {
        mockAirport = new Airport(); // Replace with mock or appropriate constructor
        radio = new Radio(mockAirport);
    }

    @Test
    void testInitialization() {
        Field[] fields = radio.getFields();
        assertNotNull(fields, "Fields array should not be null.");
        assertEquals(3, fields.length, "Fields array should have three elements.");
        assertTrue(fields[0].isOccupied(), "Field 0 should be occupied at initialization.");
        assertFalse(fields[1].isOccupied(), "Field 1 should not be occupied at initialization.");
        assertFalse(fields[2].isOccupied(), "Field 2 should not be occupied at initialization.");
    }

    @Test
    void testPlaceDiceValid() {
        boolean result = radio.placeDice(0, 4, true);
        assertTrue(result, "Placing dice on a valid field should return true.");
        assertEquals(4, radio.getFields()[0].getFieldDiceValue(), "Field 0 should have dice value 4.");
    }

    @Test
    void testPlaceDiceInvalidIndex() {
        boolean result = radio.placeDice(-1, 4, true);
        assertFalse(result, "Placing dice with invalid index should return false.");

        result = radio.placeDice(3, 4, true);
        assertFalse(result, "Placing dice with index out of bounds should return false.");
    }

    @Test
    void testPlaceDiceAlreadyOccupied() {
        radio.placeDice(0, 4, true);
        boolean result = radio.placeDice(0, 5, false);
        assertFalse(result, "Placing dice on an already occupied field should return false.");
    }

    @Test
    void testResetRound() {
        radio.placeDice(0, 4, true);
        radio.placeDice(1, 3, false);
        radio.placeDice(2, 2, true);

        radio.resetRound();

        Field[] fields = radio.getFields();
        assertNotNull(fields, "Fields array should not be null after reset.");
        assertEquals(3, fields.length, "Fields array should still have three elements after reset.");
        assertTrue(fields[0].isOccupied(), "Field 0 should be occupied after reset.");
        assertFalse(fields[1].isOccupied(), "Field 1 should not be occupied after reset.");
        assertFalse(fields[2].isOccupied(), "Field 2 should not be occupied after reset.");
    }

    @Test
    void testIsOccupied() {
        assertTrue(radio.isOccupied(0), "Field 0 should initially be occupied.");
        assertFalse(radio.isOccupied(1), "Field 1 should initially not be occupied.");
        assertFalse(radio.isOccupied(2), "Field 2 should initially not be occupied.");
    }

}
