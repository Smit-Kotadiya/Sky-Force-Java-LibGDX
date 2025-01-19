package com.quantumcraft.skyteam;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class WheelsTest {

    private Wheels wheels;

    @BeforeEach
    public void setUp() {
        wheels = new Wheels();
    }

    @Test
    public void testInitialPosition() {
        // Überprüfen, ob die anfängliche Position korrekt ist
        assertEquals(5, wheels.getCurrentPosition(), "Initial position should be 5");
    }

    @Test
    public void testPlaceDiceSuccess() {
        // Würfel erfolgreich auf einem Feld platzieren
        boolean result = wheels.placeDice(0, 2, true);

        assertTrue(result, "Dice should be successfully placed on field 0");
        assertTrue(wheels.getFields()[0].isSwitchActive(), "Switch for field 0 should be activated");
        assertEquals(2, wheels.getFields()[0].getFieldDiceValue(), "Field 0 should have dice value 2");
    }

    @Test
    public void testPlaceDiceFailInvalidFieldIndex() {
        // Test für ungültigen Feldindex
        boolean result = wheels.placeDice(-1, 2, true);
        assertFalse(result, "Should return false for invalid field index -1");

        result = wheels.placeDice(3, 4, true);
        assertFalse(result, "Should return false for invalid field index 3");
    }

    @Test
    public void testPlaceDiceFailSwitchActive() {
        // Schalter ist bereits aktiv, Platzieren sollte fehlschlagen
        wheels.placeDice(1, 4, true); // Schalter aktivieren
        boolean result = wheels.placeDice(1, 4, true);

        assertFalse(result, "Should not allow placing dice on a field with an active switch");
    }

    @Test
    public void testMovePart() {
        // Überprüfen, ob `movePart` korrekt funktioniert
        wheels.placeDice(0, 2, true); // Schalter aktivieren und Position bewegen
        assertEquals(6, wheels.getCurrentPosition(), "Current position should increment to 6 after placing dice");

        wheels.placeDice(1, 4, true);
        assertEquals(7, wheels.getCurrentPosition(), "Current position should increment to 7 after placing dice");

        wheels.placeDice(2, 6, true);
        assertEquals(8, wheels.getCurrentPosition(), "Current position should increment to 8 after placing dice");

        wheels.placeDice(2, 6, true); // Überprüfen, dass Position nicht über 9 hinausgeht
        assertEquals(8, wheels.getCurrentPosition(), "Position should not exceed 9");
    }
}
