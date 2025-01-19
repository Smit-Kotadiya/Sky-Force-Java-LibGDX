package com.quantumcraft.skyteam;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DiceTest {

    private Dice dice;

    @BeforeEach
    public void setup() {
        dice = new Dice();
    }

    @Test
    public void testRollDice() {
        int result = dice.rolldice();
        assertTrue(result >= 1 && result <= 6, "Rolled dice value should be between 1 and 6");
    }

    @Test
    public void testSetValue() {
        dice.setValue(4);
        assertEquals(4, dice.getvalue(), "Dice value should be set to 4");
    }

    @Test
    public void testGetValueAfterRoll() {
        dice.rolldice();
        int value = dice.getvalue();
        assertTrue(value >= 1 && value <= 6, "Dice value after rolling should be between 1 and 6");
    }

    @Test
    public void testMultipleRolls() {
        for (int i = 0; i < 10; i++) {
            int result = dice.rolldice();
            assertTrue(result >= 1 && result <= 6, "Rolled dice value should be between 1 and 6 on roll " + (i + 1));
        }
    }
}

