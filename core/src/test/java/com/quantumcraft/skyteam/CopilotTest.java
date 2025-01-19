package com.quantumcraft.skyteam;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

public class CopilotTest {

    private Copilot copilot;

    @BeforeEach
    public void setup() {
        copilot = new Copilot();
        copilot.diceValues = new ArrayList<>();
        copilot.placedDice = new ArrayList<>();
        copilot.RerollState = new ArrayList<>();

        for (int i = 0; i < 4; i++) {
            copilot.diceValues.add(0);
            copilot.placedDice.add(false);
            copilot.RerollState.add(false);
        }
    }

    @Test
    public void testMakeCoPilotValues() {
        copilot.makeCoPilotValues();
        assertEquals(4, copilot.diceValues.size(), "Copilot should roll 4 dice");
        for (int value : copilot.diceValues) {
            assertTrue(value >= 1 && value <= 6, "Dice value should be between 1 and 6");
        }
        assertTrue(copilot.rollState, "Roll state should be set to true after rolling dice");
    }

    @Test
    public void testSelectCopilotDices() {
        copilot.makeCoPilotValues();
        copilot.Select_CopilotDices(2);
        assertEquals(2, copilot.DiceSelected_index, "Selected dice index should be updated");
    }

    @Test
    public void testPlaceFlaps() {
        copilot.makeCoPilotValues();
        copilot.diceValues.set(0, 1);
        copilot.Select_CopilotDices(0);
        copilot.place_flaps(0);

        assertTrue(copilot.flaps[0], "Flaps state for field 0 should be true");
        assertTrue(copilot.placedDice.get(0), "Dice should be marked as placed");
        assertEquals(-1, copilot.DiceSelected_index, "Selected dice index should be reset to -1");
    }

    @Test
    public void testPlaceRocket() {
        copilot.makeCoPilotValues();
        copilot.diceValues.set(1, 3);
        copilot.Select_CopilotDices(1);
        copilot.place_rocket(0);

        assertTrue(copilot.rocketState[0], "Rocket state for field 0 should be true");
        assertTrue(copilot.placedDice.get(1), "Dice should be marked as placed");
        assertEquals(-1, copilot.DiceSelected_index, "Selected dice index should be reset to -1");
    }

    @Test
    public void testCopilotPlacesCoffee() {
        copilot.makeCoPilotValues();
        copilot.diceValues.set(2, 5);
        copilot.Select_CopilotDices(2);
        copilot.copilotPlacesCoffee(0);

        assertTrue(Player.coffee[0], "Coffee state for field 0 should be true");
        assertTrue(copilot.placedDice.get(2), "Dice should be marked as placed");
        assertEquals(-1, copilot.DiceSelected_index, "Selected dice index should be reset to -1");
    }

    @Test
    public void testResetAll() {
        copilot.makeCoPilotValues();
        copilot.diceValues.set(0, 5);
        copilot.placedDice.set(0, true);
        copilot.RerollState.set(0, true);
        copilot.rocketState[0] = true;

        copilot.resetAll();

        assertTrue(copilot.diceValues.isEmpty(), "Dice values should be cleared");
        assertFalse(copilot.rollState, "Roll state should be reset");
        assertEquals(0, copilot.orientationState, "Orientation state should be reset");
        assertEquals(0, copilot.engineState, "Engine state should be reset");
        assertFalse(copilot.rocketState[0], "Rocket state for field 0 should be reset");
        assertFalse(Player.coffee[0], "Coffee state should be reset");
        assertEquals(-1, copilot.DiceSelected_index, "Selected dice index should be reset");
    }
}
