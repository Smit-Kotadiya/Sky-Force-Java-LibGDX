package com.quantumcraft.skyteam;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class EngineTest {

    private Engine engine;
    private Wheels wheels;
    private Flaps flaps;
    private Breaks breaks;

    @BeforeEach
    public void setUp() {
        wheels = new Wheels();
        flaps = new Flaps();
        breaks = new Breaks();
        engine = new Engine(wheels, flaps, breaks);
    }

    @Test
    public void testInitialState() {
        // Überprüfen, ob die Felder initial leer sind
        assertTrue(engine.getAField(0).isOccupied(), "Field 0 should initially be empty");
        assertTrue(engine.getAField(1).isOccupied(), "Field 1 should initially be empty");
        // Überprüfen, ob Speed und Win initial korrekt sind
        assertEquals(0, engine.getSpeed(), "Initial speed should be 0");
        assertFalse(engine.getWin(), "Win should initially be false");
    }

    @Test
    public void testPlaceDiceSuccess() {
        // Test für erfolgreiches Platzieren von Würfeln
        boolean result1 = engine.placeDice(0, 3, true);
        assertTrue(result1, "Dice should be placed successfully on field 0");
        assertFalse(engine.getAField(0).isOccupied(), "Field 0 should now be occupied");

        boolean result2 = engine.placeDice(1, 4, false);
        assertTrue(result2, "Dice should be placed successfully on field 1");
        assertFalse(engine.getAField(1).isOccupied(), "Field 1 should now be occupied");

        assertTrue(engine.fieldsFilled(), "All fields should be filled after placing dice");
    }

    @Test
    public void testCalculateSpeed() {
        // Testet die Berechnung der Geschwindigkeit basierend auf den Feldern und Komponenten
        engine.placeDice(0, 3, true);
        engine.placeDice(1, 4, false);

        assertEquals(7, engine.getAField(0).getFieldDiceValue() + engine.getAField(1).getFieldDiceValue(), "Sum of dice values should be correct");
        assertTrue(engine.getWin(), "Win condition should be true after calculation");

        int speed = engine.getSpeed();
        assertTrue(speed >= 0 && speed <= 2, "Speed should be within valid range (0, 1, or 2)");
    }

    @Test
    public void testResetRound() {
        // Testet das Zurücksetzen der Runde
        engine.placeDice(0, 3, true);
        engine.placeDice(1, 4, false);
        assertTrue(engine.fieldsFilled(), "Fields should be filled before reset");

        engine.resetRound();
        assertTrue(engine.getAField(0).isOccupied(), "Field 0 should be empty after reset");
        assertTrue(engine.getAField(1).isOccupied(), "Field 1 should be empty after reset");
        assertFalse(engine.getWin(), "Win should be reset to false");
    }

    @Test
    public void testFieldsFilled() {
        // Testet die Methode fieldsFilled()
        assertFalse(engine.fieldsFilled(), "Fields should not be filled initially");

        engine.placeDice(0, 3, true);
        assertFalse(engine.fieldsFilled(), "Fields should not be filled after placing one dice");

        engine.placeDice(1, 4, false);
        assertTrue(engine.fieldsFilled(), "Fields should be filled after placing both dice");
    }
}
