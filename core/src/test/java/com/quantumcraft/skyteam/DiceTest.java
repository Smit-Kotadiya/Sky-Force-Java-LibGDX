package com.quantumcraft.skyteam;

import com.badlogic.gdx.math.Vector2;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DiceTest {

    private Dice dice;

    @BeforeEach
    void setUp() {
        dice = new Dice();
    }

    @Test
    void testRolldice() {
        // Act
        int roll = dice.rolldice();

        // Assert
        assertTrue(roll >= 1 && roll <= 6, "The dice roll should return a value between 1 and 6.");
    }

    @Test
    void testSetAndGetPilotDicePositions() {
        // Arrange
        int index = 0;
        float expectedX = 100f;
        float expectedY = 150f;

        // Act
        dice.setPilot_DicePositions(index, expectedX, expectedY);
        Vector2 position = dice.getPilot_DicePositions(index);
        System.out.println(position.x +"and"+ position.y);

        // Assert
        assertNotNull(position, "The position should not be null.");
        assertEquals(expectedX, position.x, "The X coordinate of the pilot dice should match.");
        assertEquals(expectedY, position.y, "The Y coordinate of the pilot dice should match.");
    }

    @Test
    void testSetAndGetCoPilotDicePositions() {
        // Arrange
        int index = 1;
        float expectedX = 200f;
        float expectedY = 250f;

        // Act
        dice.setCoPilot_DicePositions(index, expectedX, expectedY);
        Vector2 position = dice.getCoPilot_DicePositions(index);

        // Assert
        assertNotNull(position, "The position should not be null.");
        assertEquals(expectedX, position.x, "The X coordinate of the co-pilot dice should match.");
        assertEquals(expectedY, position.y, "The Y coordinate of the co-pilot dice should match.");
    }

    @Test
    void testSetPilotDicePositionsOutOfBounds() {
        // Arrange
        int invalidIndex = 5; // Index out of bounds, since there are only 4 positions
        float x = 100f;
        float y = 150f;

        // Act
        dice.setPilot_DicePositions(invalidIndex, x, y);

        // Assert
        assertNull(dice.getPilot_DicePositions(invalidIndex), "Position for an out-of-bounds index should return null.");
    }

    @Test
    void testSetCoPilotDicePositionsOutOfBounds() {
        // Arrange
        int invalidIndex = 5; // Index out of bounds, since there are only 4 positions
        float x = 200f;
        float y = 250f;

        // Act
        dice.setCoPilot_DicePositions(invalidIndex, x, y);

        // Assert
        assertNull(dice.getCoPilot_DicePositions(invalidIndex), "Position for an out-of-bounds index should return null.");
    }
}
