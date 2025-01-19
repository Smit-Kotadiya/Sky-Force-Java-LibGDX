package com.quantumcraft.skyteam;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class CoffeeTest {

    private Coffee coffee;
    private Field mockField1;
    private Field mockField2;
    private Field mockField3;

    @BeforeEach
    public void setUp() {
        coffee = new Coffee();

        // Mocking the Field class
        mockField1 = mock(Field.class);
        mockField2 = mock(Field.class);
        mockField3 = mock(Field.class);

        // Injecting mocks into coffee object
        Field[] mockFields = {mockField1, mockField2, mockField3};
        Field[] coffeeFields = coffee.getFields();
        for (int i = 0; i < coffeeFields.length; i++) {
            coffeeFields[i] = mockFields[i];
        }
    }

    @Test
    public void testInitialCoffeeSlots() {
        // Verify all coffee slots are initially false
        boolean[] coffeeSlots = coffee.getCoffeeSlotsStatus();
        for (boolean slot : coffeeSlots) {
            assertFalse(slot, "Coffee slot should initially be false");
        }
    }

    @Test
    public void testActivateCoffee() {
        // Activate coffee slots and check their status
        assertTrue(coffee.activateCoffee(), "First slot activation should succeed");
        assertTrue(coffee.activateCoffee(), "Second slot activation should succeed");
        assertTrue(coffee.activateCoffee(), "Third slot activation should succeed");
        assertFalse(coffee.activateCoffee(), "Fourth activation should fail as all slots are active");

        boolean[] coffeeSlots = coffee.getCoffeeSlotsStatus();
        assertArrayEquals(new boolean[]{true, true, true}, coffeeSlots, "All slots should be active");
    }

    @Test
    public void testPlaceDiceOnField() {
        // Configure mock to allow dice placement
        when(mockField1.canPlaceDice(5, null)).thenReturn(true);

        // Test dice placement
        assertTrue(coffee.placeDiceOnField(0, 5), "Dice placement should succeed");
        verify(mockField1).setFieldDiceValue(5); // Verify dice value was set
        assertTrue(coffee.hasActiveCoffeeSlot(), "Coffee slot should be activated after dice placement");

        // Test invalid field index
        assertFalse(coffee.placeDiceOnField(-1, 5), "Dice placement with invalid field index should fail");
        assertFalse(coffee.placeDiceOnField(3, 5), "Dice placement with out-of-bounds field index should fail");
    }

    @Test
    public void testUseCoffee() {
        // Activate coffee slots
        coffee.activateCoffee();
        coffee.activateCoffee();
        coffee.activateCoffee();

        // Test using coffee
        coffee.useCoffee(3, true); // Normal usage
        boolean[] slotsAfterFirstUse = coffee.getCoffeeSlotsStatus();
        assertArrayEquals(new boolean[]{true, true, false}, slotsAfterFirstUse, "One coffee slot should be used");

        //Test using invalid increase of dicevalue = 6
        boolean[] slotsBeforeInvalidUse = coffee.getCoffeeSlotsStatus();
        System.out.println("Slots before invalid use: " + Arrays.toString(slotsBeforeInvalidUse));
        coffee.useCoffee(6, true);
        boolean[] slotsAfterInvalidUse = coffee.getCoffeeSlotsStatus();
        System.out.println("Slots after invalid use: " + Arrays.toString(slotsAfterInvalidUse));
        assertArrayEquals(slotsBeforeInvalidUse, slotsAfterInvalidUse, "No coffee slot should be used for invalid increase action");

        coffee.useCoffee(1, false); // Edge case: diceValue = 1, increase = false
        boolean[] slotsAfterEdgeCase = coffee.getCoffeeSlotsStatus();
        assertArrayEquals(new boolean[]{true, false, false}, slotsAfterEdgeCase, "No slot should be used for invalid diceValue");
    }

    @Test
    public void testHasActiveCoffeeSlot() {
        assertFalse(coffee.hasActiveCoffeeSlot(), "Initially, no coffee slot should be active");

        coffee.activateCoffee();
        assertTrue(coffee.hasActiveCoffeeSlot(), "After activation, there should be an active coffee slot");

        coffee.useCoffee(3, true);
        coffee.useCoffee(3, true);
        coffee.useCoffee(3, true);
        assertFalse(coffee.hasActiveCoffeeSlot(), "After using all slots, no slot should be active");
    }

    @Test
    public void testInvalidFieldIndex() {
        assertFalse(coffee.placeDiceOnField(-1, 4), "Placing dice on an invalid field index should return false");
        assertFalse(coffee.placeDiceOnField(3, 4), "Placing dice on an out-of-bounds index should return false");
    }
}
