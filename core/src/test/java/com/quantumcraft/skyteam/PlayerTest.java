package com.quantumcraft.skyteam;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

public class PlayerTest {

    private Player player;

    @BeforeEach
    public void setup() {
        player = new Player();

        player.diceValues = new ArrayList<>();
        player.placedDice = new ArrayList<>();
        player.RerollState = new ArrayList<>();

        for (int i = 0; i < 4; i++) {
            player.diceValues.add(0);
            player.placedDice.add(false);
            player.RerollState.add(false);
        }
    }

    @Test
    public void testRollDice() {
        ArrayList<Integer> rolledValues = player.roll_dice();
        assertEquals(4, rolledValues.size());
        for (int value : rolledValues) {
            assertTrue(value >= 1 && value <= 6, "Dice value should be between 1 and 6");
        }
    }

    @Test
    public void testPlaceOrientation() {
        player.DiceSelected_index = 0;
        player.place_orientation();

        assertTrue(player.placedDice.get(0), "Dice should be marked as placed");
        assertEquals(1, player.orientationState, "Orientation state should be set to 1");
        assertEquals(-1, player.DiceSelected_index, "Selected dice index should be reset to -1");
    }

    @Test
    public void testPlaceEngine() {
        player.DiceSelected_index = 1;
        player.place_engine();

        assertTrue(player.placedDice.get(1), "Dice should be marked as placed");
        assertEquals(1, player.engineState, "Engine state should be set to 1");
        assertEquals(-1, player.DiceSelected_index, "Selected dice index should be reset to -1");
    }

    @Test
    public void testPlaceCoffee() {
        player.DiceSelected_index = 2;
        player.place_coffee(0);

        assertTrue(Player.coffee[0], "Coffee slot 0 should be marked as used");
        assertTrue(player.placedDice.get(2), "Dice should be marked as placed");
        assertEquals(-1, player.DiceSelected_index, "Selected dice index should be reset to -1");
    }

    @Test
    public void testUseCoffeeRise() {
        player.coffeestate = true;
        player.diceValues.set(0, 3);
        player.useCoffeeRise(0);

        assertEquals(4, player.diceValues.get(0), "Dice value should increase by 1");
        assertFalse(player.coffeestate, "Coffee state should be reset");
    }

    @Test
    public void testUseCoffeeFall() {
        player.coffeestate = true;
        player.diceValues.set(1, 5);
        player.useCoffeeFall(1);

        assertEquals(4, player.diceValues.get(1), "Dice value should decrease by 1");
        assertFalse(player.coffeestate, "Coffee state should be reset");
    }



    @Test
    public void testRerollSelectedDice() {
        player.RerollState.set(0, true);
        player.RerollState.set(2, true);

        player.rerollSelectedDice();

        assertTrue(player.diceValues.get(0) >= 1 && player.diceValues.get(0) <= 6, "Dice 0 should be rerolled");
        assertTrue(player.diceValues.get(2) >= 1 && player.diceValues.get(2) <= 6, "Dice 2 should be rerolled");
        assertFalse(player.RerollState.get(0), "Reroll state for dice 0 should be reset");
        assertFalse(player.RerollState.get(2), "Reroll state for dice 2 should be reset");
    }

    @Test
    public void testResetAll() {
        player.diceValues.set(0, 5);
        player.placedDice.set(0, true);
        player.RerollState.set(0, true);
        Player.coffee[0] = true;
        player.coffeestate = true;
        player.orientationState = 1;
        player.engineState = 1;

        player.resetAll();

        assertTrue(player.diceValues.isEmpty(), "Dice values should be cleared");
        assertFalse(player.rollState, "Roll state should be reset");
        assertEquals(0, player.orientationState, "Orientation state should be reset");
        assertEquals(0, player.engineState, "Engine state should be reset");
        assertFalse(Player.coffee[0], "Coffee state should be reset");
        assertFalse(player.coffeestate, "Coffee active state should be reset");
        assertEquals(-1, player.DiceSelected_index, "Selected dice index should be reset");
    }
}
