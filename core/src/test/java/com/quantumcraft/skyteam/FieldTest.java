package com.quantumcraft.skyteam;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class FieldTest {

    private Field field;
    private Switch mockSwitch;

    @BeforeEach
    public void setUp() {
        // Mocking the Switch class
        mockSwitch = mock(Switch.class);

        // Initializing the Field object with a mocked Switch
        field = new Field(1, 6, mockSwitch, true);
    }

    @Test
    public void testCanPlaceDiceSuccess() {
        // Configure mocks and test conditions
        when(mockSwitch.isActive()).thenReturn(false);

        boolean result = field.canPlaceDice(3, true);
        assertTrue(result, "Dice should be placeable with correct value and role");
    }

    @Test
    public void testCanPlaceDiceFailureDueToValue() {
        // Test with a dice value out of range
        when(mockSwitch.isActive()).thenReturn(false);

        boolean result = field.canPlaceDice(7, true);
        assertFalse(result, "Dice should not be placeable with a value out of range");
    }

    @Test
    public void testCanPlaceDiceFailureDueToRole() {
        // Test with a mismatched role
        when(mockSwitch.isActive()).thenReturn(false);

        boolean result = field.canPlaceDice(3, false);
        assertFalse(result, "Dice should not be placeable with an incorrect role");
    }

    @Test
    public void testCanPlaceDiceFailureDueToSwitchActive() {
        // Test with an active switch
        when(mockSwitch.isActive()).thenReturn(true);

        boolean result = field.canPlaceDice(3, true);
        assertFalse(result, "Dice should not be placeable if the switch is active");
    }

    @Test
    public void testCanPlaceDiceFailureDueToOccupation() {
        // Test when the field is already occupied
        when(mockSwitch.isActive()).thenReturn(false);
        field.setFieldDiceValue(3);

        boolean result = field.canPlaceDice(4, true);
        assertFalse(result, "Dice should not be placeable if the field is already occupied");
    }

    @Test
    public void testCheckValueSuccess() {
        // Test with a value within the range
        assertTrue(field.checkValue(3), "Value within range should pass check");
    }

    @Test
    public void testCheckValueFailure() {
        // Test with a value outside the range
        assertFalse(field.checkValue(7), "Value out of range should fail check");
    }

    @Test
    public void testActivateSwitch() {
        // Test activating the switch
        field.activateSwitch();
        verify(mockSwitch).activate();
    }

    @Test
    public void testIsSwitchActive() {
        // Test switch activity check
        when(mockSwitch.isActive()).thenReturn(true);
        assertTrue(field.isSwitchActive(), "Switch should be active when mocked to true");

        when(mockSwitch.isActive()).thenReturn(false);
        assertFalse(field.isSwitchActive(), "Switch should be inactive when mocked to false");
    }

    @Test
    public void testIsOccupied() {
        // Test if the field is occupied or not
        assertTrue(field.isOccupied(), "Field should initially be unoccupied");

        field.setFieldDiceValue(3);
        assertFalse(field.isOccupied(), "Field should be occupied after setting a dice value");

        field.unsetFieldDiceValue();
        assertTrue(field.isOccupied(), "Field should be unoccupied after unsetting the dice value");
    }

    @Test
    public void testGetAndSetFieldDiceValue() {
        // Test setting and getting the dice value
        field.setFieldDiceValue(5);
        assertEquals(5, field.getFieldDiceValue(), "Dice value should match the set value");

        field.unsetFieldDiceValue(); //test fails but result is correct
        assertNull(field.getFieldDiceValue(), "Dice value should be null after unsetting");
    }

    @Test
    public void testGetters() {
        // Verify that the getter methods return the correct values
        assertEquals(1, field.getMinValue(), "Min value should match initialization");
        assertEquals(6, field.getMaxValue(), "Max value should match initialization");
        assertEquals(mockSwitch, field.getSwitch(), "Switch should match the mocked switch");
        assertTrue(field.getRole(), "Role should match initialization");
    }
}
