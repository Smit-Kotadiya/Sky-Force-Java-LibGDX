package com.quantumcraft.skyteam;

import com.badlogic.gdx.math.Vector2;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;

class PlayerTest {

    private Player player;
    private Dice dice;

    @BeforeEach
    void setUp() {
        player = new Player();
        dice = new Dice(); // Assuming Dice is a separate class that simulates rolling dice
    }

    @Test
    void testRollDice() {
        // Test if roll_dice generates 4 dice values
        ArrayList<Integer> diceValues = player.roll_dice();
        assertEquals(4, diceValues.size(), "There should be exactly 4 dice values.");
        for (Integer value : diceValues) {
            assertTrue(value >= 1 && value <= 6, "Dice value should be between 1 and 6.");
        }
    }

    @Test
    void testSelectDice() {
        // Test if select_dice sets the index correctly
        player.diceValues = new ArrayList<>();
        player.diceValues.add(3);  // Simulate dice values being set
        player.diceValues.add(5);

        player.select_dice(1);
        assertEquals(1, player.DiceSelected_index, "Selected dice index should be 1.");
    }

    @Test
    void testPlaceOrientation() {
        // Test if dice is placed in the pilot's position correctly
        player.diceValues = new ArrayList<>();
        player.diceValues.add(3);
        player.placedDice = new ArrayList<>();
        player.placedDice.add(false); // mark dice as not placed

        player.Pilot_PossiblePositions = new ArrayList<>();
        player.Pilot_PossiblePositions.add(new Vector2(100f, 200f)); // set possible position for pilot
        player.CoPilot_PossiblePositions = new ArrayList<>();
        player.CoPilot_PossiblePositions.add(new Vector2(100f, 200f));
        player.select_dice(0);
        player.place_orientation();

        // Check if dice has been placed
        assertTrue(player.placedDice.get(0), "Dice should be placed.");
    }

    @Test
    void testPlaceEngine() {
        // Test placing dice on engine
        player.diceValues = new ArrayList<>();
        player.diceValues.add(2);
        player.placedDice = new ArrayList<>();
        player.placedDice.add(false);

        player.Pilot_PossiblePositions = new ArrayList<>();
        player.Pilot_PossiblePositions.add(new Vector2(150f, 250f));
        player.CoPilot_PossiblePositions = new ArrayList<>();
        player.CoPilot_PossiblePositions.add(new Vector2(150f, 250f));
        player.CoPilot_PossiblePositions.add(new Vector2(150f, 250f));

        player.select_dice(0);
        player.place_engine();

        assertTrue(player.placedDice.get(0), "Dice should be placed on engine.");
    }

    @Test
    void testPlaceCoffee() {
        // Test placing coffee dice (pilot role)
        player.diceValues = new ArrayList<>();
        player.diceValues.add(6);
        player.placedDice = new ArrayList<>();
        player.placedDice.add(false);

        player.Coffee_PossiblePositions = new ArrayList<>();
        player.Coffee_PossiblePositions.add(new Vector2(200f, 300f));

        player.select_dice(0);
        player.place_coffee(0);

        // Check that coffee has been placed
        assertTrue(player.coffee[0], "Coffee dice should be placed.");
        assertTrue(player.placedDice.get(0), "Dice should be placed.");
    }

    @Test
    void testRerollSelectedDice() {
        // Test rerolling dice
        player.diceValues = new ArrayList<>();
        player.diceValues.add(2);
        player.diceValues.add(4);
        player.diceValues.add(5);
        player.diceValues.add(1);

        // Simulate reroll state
        player.RerollState = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            player.RerollState.add(false); // No rerolls initially
        }

        ArrayList<Integer> indices = new ArrayList<>();
        indices.add(2);

        player.RerollState(indices); // Reroll the third dice (index 2)
        System.out.println(player.RerollState);
        player.rerollSelectedDice();
        System.out.println(player.diceValues);

        // Check that the rerolled dice has a new value
        assertNotEquals(5, player.diceValues.get(2), "The rerolled dice value should not be the same.");
    }

    @Test
    void testIsDiceFlaggedForReroll() {
        // Test if dice are flagged for reroll
        player.diceValues = new ArrayList<>();
        player.diceValues.add(2);
        player.diceValues.add(4);

        player.RerollState = new ArrayList<>();
        player.RerollState.add(true);  // First dice is flagged for reroll
        player.RerollState.add(false); // Second dice is not flagged

        assertTrue(player.isDiceFlaggedForReroll(0), "First dice should be flagged for reroll.");
        assertFalse(player.isDiceFlaggedForReroll(1), "Second dice should not be flagged for reroll.");
    }
}
