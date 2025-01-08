package com.quantumcraft.skyteam;

import com.badlogic.gdx.math.Vector2;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class PilotTest {
}
    /*private Pilot pilot;
  private Dice dice;
    @BeforeEach
    void setUp() {
        pilot = new Pilot();
        pilot.diceValues = new ArrayList<>(Arrays.asList(1, 2, 3, 4));
        pilot.placedDice = new ArrayList<>(Arrays.asList(false, false, false, false));
   dice =new Dice();
    }

    @Test
    void testRollPilotDices() {
        pilot.Roll_PilotDices();

        assertNotNull(pilot.diceValues);
        assertEquals(4, pilot.diceValues.size());
        System.out.println("Generated dice values: " + pilot.diceValues);

        for (int value : pilot.diceValues) {
            assertTrue(value >= 1 && value <= 6, "Dice values should be between 1 and 6");
        }
    }

    @Test
    void testSelectPilotDices() {
        pilot.Select_PilotDices(2);
        assertEquals(2, pilot.DiceSelected_index, "Selected index should match the provided value");
    }


    @Test
    void testPlaceOrientation() {
        // Arrange
        pilot.diceValues = new ArrayList<>(Arrays.asList(1, 2, 3, 4)); // Example values
        pilot.placedDice = new ArrayList<>(Arrays.asList(false, false, false, false));
        pilot.DiceSelected_index = 1; // Select the second dice

        // Act
        pilot.place_orientation();

        // Assert
        assertTrue(pilot.placedDice.get(1), "Dice at index 1 should be marked as placed");
        assertEquals(-1, pilot.DiceSelected_index, "DiceSelected_index should be reset to -1");

        // Check the dice position in the Dice class
        Vector2 expectedPosition = pilot.Pilot_PossiblePositions.get(0); // First position for orientation
        Vector2 actualPosition = pilot.dice.getPilot_DicePositions(1);
        assertEquals(expectedPosition, actualPosition, "Dice position should match the orientation position");
    }

    @Test
    void testPlaceWheels() {
        pilot.DiceSelected_index = 0;
        pilot.diceValues.set(0, 1); // Set dice value to match wheel placement conditions
        pilot.place_wheels(0);

        assertTrue(pilot.placedDice.get(0), "Dice should be placed");
        //assertTrue(pilot.wheels[0], "Wheel at index 0 should be set");
    }

    @Test
    void testPlaceWheelsInvalidIndex() {
        pilot.DiceSelected_index = 0;
        pilot.diceValues.set(0, 1);
        pilot.place_wheels(1); // Attempting to place in the wrong wheel index

        assertFalse(pilot.wheels[1], "Wheel at index 1 should not be set for dice value 1");
    }

    @Test
    void testPlaceBrakes() {
        // Set up dice and brakes for testing
        pilot.DiceSelected_index = 0;
        pilot.diceValues.set(0, 2);
        pilot.place_brakes(0);

        assertTrue(pilot.placedDice.get(0), "Dice should be placed");
        assertTrue(pilot.brakesState[0], "Brake at index 0 should be set");

        // Test sequential placement of brakes
        pilot.DiceSelected_index = 1;
        pilot.diceValues.set(1, 4);
        pilot.place_brakes(1);

        assertTrue(pilot.brakesState[1], "Brake at index 1 should be set after brake 0");

        pilot.DiceSelected_index = 2;
        pilot.diceValues.set(2, 6);
        pilot.place_brakes(2);

        assertTrue(pilot.brakesState[2], "Brake at index 2 should be set after brake 1");
    }

    @Test
    void testPlaceBrakesInvalidSequence() {
        // Attempt to place brakes out of sequence
        pilot.DiceSelected_index = 1;
        pilot.diceValues.set(1, 4);
        pilot.place_brakes(1);

        assertFalse(pilot.brakesState[1], "Brake at index 1 should not be set without brake 0");
    }

    @Test
    void testPlaceBrakesInvalidDiceValue() {
        pilot.DiceSelected_index = 0;
        pilot.diceValues.set(0, 3); // Invalid value for brakes
        pilot.place_brakes(0);

        assertFalse(pilot.brakesState[0], "Brake at index 0 should not be set for invalid dice value");
    }
}
*/
