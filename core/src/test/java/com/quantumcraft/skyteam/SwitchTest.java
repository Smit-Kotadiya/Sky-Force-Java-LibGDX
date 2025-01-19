package com.quantumcraft.skyteam;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class SwitchTest {

    private Switch aSwitch;

    @BeforeEach
    public void setUp() {
        aSwitch = new Switch();
    }

    @Test
    public void testInitialState() {
        // Überprüfen, ob der Schalter initial nicht aktiv ist
        assertFalse(aSwitch.isActive(), "Switch should initially be inactive");
    }

    @Test
    public void testActivate() {
        // Aktivieren des Schalters und Überprüfen des Zustands
        aSwitch.activate();
        assertTrue(aSwitch.isActive(), "Switch should be active after activation");
    }

    @Test
    public void testMultipleActivations() {
        // Mehrfaches Aktivieren des Schalters
        aSwitch.activate();
        aSwitch.activate(); // Zweites Mal aktivieren, sollte keinen Unterschied machen
        assertTrue(aSwitch.isActive(), "Switch should remain active after multiple activations");
    }
}
