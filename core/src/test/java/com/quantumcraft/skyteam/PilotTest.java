package com.quantumcraft.skyteam;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

public class PilotTest {

    private Pilot pilot;

    @BeforeEach
    public void setup() {
        pilot = new Pilot();
        pilot.diceValues = new ArrayList<>();
        pilot.placedDice = new ArrayList<>();
        pilot.RerollState = new ArrayList<>();

        for (int i = 0; i < 4; i++) {
            pilot.diceValues.add(0);
            pilot.placedDice.add(false);
            pilot.RerollState.add(false);
        }
    }

    @Test
    public void testMakePilotValues() {
        pilot.makePilotValues();
        assertEquals(4, pilot.diceValues.size(), "Pilot should roll 4 dice");
        for (int value : pilot.diceValues) {
            assertTrue(value >= 1 && value <= 6, "Dice value should be between 1 and 6");
        }
        assertTrue(pilot.rollState, "Roll state should be set to true after rolling dice");
    }

    @Test
    public void testSelectPilotDices() {
        pilot.makePilotValues();
        pilot.Select_PilotDices(2);
        assertEquals(2, pilot.DiceSelected_index, "Selected dice index should be updated");
    }

    @Test
    public void testPlaceWheels() {
        pilot.makePilotValues();
        pilot.diceValues.set(0, 1);
        pilot.Select_PilotDices(0);
        pilot.place_wheels(0);

        assertTrue(pilot.wheelsState[0], "Wheels state for field 0 should be true");
        assertTrue(pilot.placedDice.get(0), "Dice should be marked as placed");
        assertEquals(-1, pilot.DiceSelected_index, "Selected dice index should be reset to -1");
    }

    @Test
    public void testPlaceBrakes() {
        pilot.makePilotValues();
        pilot.diceValues.set(0, 2);
        pilot.Select_PilotDices(0);
        pilot.place_brakes(0);

        assertTrue(pilot.brakesState[0], "Brakes state for field 0 should be true");
        assertTrue(pilot.placedDice.get(0), "Dice should be marked as placed");
        assertEquals(-1, pilot.DiceSelected_index, "Selected dice index should be reset to -1");
    }

    @Test
    public void testPlaceRocket() {
        pilot.makePilotValues();
        pilot.diceValues.set(1, 3);
        pilot.Select_PilotDices(1);
        pilot.place_rocket();

        assertEquals(1, pilot.rocketState, "Rocket state should be set to 1");
        assertTrue(pilot.placedDice.get(1), "Dice should be marked as placed");
        assertEquals(-1, pilot.DiceSelected_index, "Selected dice index should be reset to -1");
    }

    @Test
    public void testPilotPlacesCoffee() {
        pilot.makePilotValues();
        pilot.diceValues.set(2, 5);
        pilot.Select_PilotDices(2);
        pilot.pilotPlacesCoffee(0);

        assertTrue(Player.coffee[0], "Coffee state for field 0 should be true");
        assertTrue(pilot.placedDice.get(2), "Dice should be marked as placed");
        assertEquals(-1, pilot.DiceSelected_index, "Selected dice index should be reset to -1");
    }

    @Test
    public void testResetAll() {
        pilot.makePilotValues();
        pilot.diceValues.set(0, 5);
        pilot.placedDice.set(0, true);
        pilot.RerollState.set(0, true);
        pilot.rocketState = 1;

        pilot.resetAll();

        assertTrue(pilot.diceValues.isEmpty(), "Dice values should be cleared");
        assertFalse(pilot.rollState, "Roll state should be reset");
        assertEquals(0, pilot.orientationState, "Orientation state should be reset");
        assertEquals(0, pilot.engineState, "Engine state should be reset");
        assertEquals(0, pilot.rocketState, "Rocket state should be reset");
        assertFalse(Player.coffee[0], "Coffee state should be reset");
        assertEquals(-1, pilot.DiceSelected_index, "Selected dice index should be reset");
    }
}
