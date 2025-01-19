package com.quantumcraft.skyteam;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class PlaneAngleTest {
    private PlaneAngle planeAngle;

    @BeforeEach
    void setUp() {
        planeAngle = new PlaneAngle();
    }

    @Test
    void testInitialization() {
        assertEquals(0, planeAngle.getAngle(), "Initial angle should be 0.");
        assertNotNull(planeAngle.getFields(), "Fields array should not be null.");
        assertEquals(2, planeAngle.getFields().length, "Fields array should have two elements.");
        assertFalse(planeAngle.getFields()[0].isOccupied(), "Initial field 0 should not be occupied.");
        assertFalse(planeAngle.getFields()[1].isOccupied(), "Initial field 1 should not be occupied.");
    }

    @Test
    void testPlaceDice() {
        boolean result1 = planeAngle.placeDice(0, 4, true);
        assertTrue(result1, "Placing dice on field 0 should return true.");
        assertEquals(4, planeAngle.getFields()[0].getFieldDiceValue(), "Field 0 should have dice value 4.");

        boolean result2 = planeAngle.placeDice(1, 3, false);
        assertTrue(result2, "Placing dice on field 1 should return true.");
        assertEquals(3, planeAngle.getFields()[1].getFieldDiceValue(), "Field 1 should have dice value 3.");
    }

    @Test
    void testCalculateAngle() {
        planeAngle.placeDice(0, 5, true);
        planeAngle.placeDice(1, 2, false);

        assertEquals(81, planeAngle.getAngle(), "Calculated angle should be 81 (difference * 27).");
    }

    @Test
    void testFieldsFilled() {
        assertTrue(planeAngle.fieldsFilled(), "Fields should initially be empty.");
        planeAngle.placeDice(0, 5, true);
        assertFalse(planeAngle.fieldsFilled(), "Fields should not be filled after placing one dice.");
        planeAngle.placeDice(1, 3, false);
        assertFalse(planeAngle.fieldsFilled(), "Fields should not be filled after placing two dice.");
    }

    @Test
    void testSafeAngle() {
        // Test safe angle
        planeAngle.placeDice(0, 5, true);
        planeAngle.placeDice(1, 3, false);
        assertTrue(planeAngle.issafeAngle(), "Angle within -54 to 54 should be safe.");

        // Test unsafe angle
        planeAngle.placeDice(0, 6, true);
        planeAngle.placeDice(1, 1, false);
        assertFalse(planeAngle.issafeAngle(), "Angle outside -54 to 54 should be unsafe.");
    }

    @Test
    void testResetRound() {
        planeAngle.placeDice(0, 4, true);
        planeAngle.placeDice(1, 2, false);
        assertNotNull(planeAngle.getFields(), "Fields should not be null before reset.");
        assertEquals(4, planeAngle.getFields()[0].getFieldDiceValue(), "Field 0 should have dice value 4 before reset.");
        assertEquals(2, planeAngle.getFields()[1].getFieldDiceValue(), "Field 1 should have dice value 2 before reset.");

        planeAngle.resetRound();

        assertEquals(0, planeAngle.getAngle(), "Angle should reset to 0 after round reset.");
        assertFalse(planeAngle.getFields()[0].isOccupied(), "Field 0 should not be occupied after reset.");
        assertFalse(planeAngle.getFields()[1].isOccupied(), "Field 1 should not be occupied after reset.");
    }
}
