package com.quantumcraft.skyteam;

import com.badlogic.gdx.math.Vector2;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class CopilotTest {

    private Copilot copilot;
    private Dice dice;

    @BeforeEach
    void setUp() {
        copilot = new Copilot();
        dice = new Dice();
        copilot.dice = dice; // Associate the Dice object with the Copilot
    }

    @Test
    void testRollCoPilotDices() {
        // Act
        copilot.Roll_CoPilotDices();

        // Assert
        assertNotNull(copilot.diceValues, "Dice values should not be null after rolling.");
        assertEquals(4, copilot.diceValues.size(), "Dice values list should contain 4 values.");
        for (int value : copilot.diceValues) {
            assertTrue(value >= 1 && value <= 6, "Dice values should be between 1 and 6.");
        }
    }

    @Test
    void testSelectCoPilotDices() {
        // Arrange
        copilot.diceValues = new ArrayList<>(Arrays.asList(1, 2, 3, 4)); // Example dice values
        int index = 2;

        // Act
        copilot.Select_CopilotDices(index);

        // Assert
        assertEquals(index, copilot.DiceSelected_index, "DiceSelected_index should be set to the selected index.");
    }

    @Test
    void testPlaceFlaps() {
        // Arrange
        copilot.diceValues = new ArrayList<>(Arrays.asList(1, 2, 4, 5)); // Example dice values
        copilot.placedDice = new ArrayList<>(Arrays.asList(false, false, false, false));
        copilot.DiceSelected_index = 0; // Select the first dice

        // Act
        copilot.place_flaps(0);

        // Assert
        assertTrue(copilot.placedDice.get(0), "The first dice should be marked as placed.");
        assertEquals(-1, copilot.DiceSelected_index, "DiceSelected_index should be reset to -1.");
        Vector2 expectedPosition = copilot.Flaps_PossiblePositions.get(0);
        Vector2 actualPosition = copilot.dice.getCoPilot_DicePositions(0);
        assertEquals(expectedPosition, actualPosition, "Dice position should match the flap position.");
    }

    @Test
    void testPlaceFlaps_InvalidIndex() {
        // Arrange
        copilot.diceValues = new ArrayList<>(Arrays.asList(1, 2, 4, 5)); // Example dice values
        copilot.placedDice = new ArrayList<>(Arrays.asList(false, false, false, false));
        copilot.DiceSelected_index = 1; // Select the second dice

        // Act
        copilot.place_flaps(2); // Attempt to place the dice in the wrong position

        // Assert
        assertFalse(copilot.placedDice.get(1), "The dice should not be marked as placed due to invalid placement.");
        assertNotEquals(-1, copilot.DiceSelected_index, "DiceSelected_index should not be reset due to invalid placement.");
    }

    @Test
    void testPlaceFlaps_SequentialPlacement() {
        // Arrange
        copilot.diceValues = new ArrayList<>(Arrays.asList(1, 3, 5, 6)); // Example dice values
        copilot.placedDice = new ArrayList<>(Arrays.asList(false, false, false, false));

        // Place the first dice
        copilot.DiceSelected_index = 0;
        copilot.place_flaps(0);

        // Act
        copilot.DiceSelected_index = 1; // Select the second dice
        copilot.place_flaps(1);

        // Assert
        assertTrue(copilot.placedDice.get(1), "The second dice should be marked as placed.");
        Vector2 expectedPosition = copilot.Flaps_PossiblePositions.get(1);
        Vector2 actualPosition = copilot.dice.getCoPilot_DicePositions(1);
        assertEquals(expectedPosition, actualPosition, "Dice position should match the flap position for index 1.");
    }
}
