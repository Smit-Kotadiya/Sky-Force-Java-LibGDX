package com.quantumcraft.skyteam;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
public class RoundTest {

    @Test
    void testConstructorAndGetters() {
        int height = 5000;
        boolean currentPlayer = true;
        boolean reroll = false;
        boolean touchDown = false;

        // Create a Round object
        Round round = new Round(height, currentPlayer, reroll, touchDown);

        // Verify each field using the getter methods
        assertEquals(height, round.getHeight(), "Height should match the value passed to the constructor.");
        assertEquals(currentPlayer, round.getcurrentPlayer(), "Current player should match the value passed to the constructor.");
        assertEquals(reroll, round.getReroll(), "Reroll should match the value passed to the constructor.");
        assertEquals(touchDown, round.getTouchDown(), "TouchDown should match the value passed to the constructor.");
    }

    @Test
    void testTouchDownTrue() {
        Round round = new Round(0, false, false, true);

        assertTrue(round.getTouchDown(), "TouchDown should be true when set in the constructor.");
    }

    @Test
    void testRerollTrue() {
        Round round = new Round(3000, true, true, false);

        assertTrue(round.getReroll(), "Reroll should be true when set in the constructor.");
    }

    @Test
    void testCurrentPlayerFalse() {
        Round round = new Round(2000, false, false, false);

        assertFalse(round.getcurrentPlayer(), "Current player should be false when set in the constructor.");
    }

    @Test
    void testHeightZero() {
        Round round = new Round(0, true, false, true);

        assertEquals(0, round.getHeight(), "Height should be 0 when set in the constructor.");
    }
}
