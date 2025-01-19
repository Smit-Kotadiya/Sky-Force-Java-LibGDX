package com.quantumcraft.skyteam;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class FlapsTest {

    private Flaps flaps;
    private Field mockField1;
    private Field mockField2;
    private Field mockField3;
    private Field mockField4;

    @BeforeEach
    public void setUp() {
        flaps = new Flaps();

        // Mocking the Field class
        mockField1 = mock(Field.class);
        mockField2 = mock(Field.class);
        mockField3 = mock(Field.class);
        mockField4 = mock(Field.class);

        // Injecting mocks into the Flaps object
        Field[] mockFields = {mockField1, mockField2, mockField3, mockField4};
        Field[] flapsFields = flaps.getFields();
        for (int i = 0; i < flapsFields.length; i++) {
            flapsFields[i] = mockFields[i];
        }
    }

    @Test
    public void testInitialPosition() {
        // Verify the initial position of Flaps
        assertEquals(9, flaps.getCurrentPosition(), "Initial position should be 9");
    }

    @Test
    public void testPlaceDiceSuccess() {
        // Configure mocks to allow dice placement
        when(mockField1.isSwitchActive()).thenReturn(false);

        // Test dice placement on the first field
        boolean result = flaps.placeDice(0, 2, true);
        assertTrue(result, "Dice placement should succeed");
        verify(mockField1).activateSwitch();
        verify(mockField1).setFieldDiceValue(2);

        // Verify position movement
        assertEquals(10, flaps.getCurrentPosition(), "Position should move to 10 after successful dice placement");
    }

    @Test
    public void testPlaceDiceFailureDueToActiveSwitch() {
        // Configure mocks to simulate an active switch
        when(mockField1.isSwitchActive()).thenReturn(true);

        // Test dice placement on a field with an active switch
        boolean result = flaps.placeDice(0, 2, true);
        assertFalse(result, "Dice placement should fail if the switch is active");

        // Verify no movement and no interaction with the field
        verify(mockField1, never()).activateSwitch();
        verify(mockField1, never()).setFieldDiceValue(anyInt());
        assertEquals(9, flaps.getCurrentPosition(), "Position should remain unchanged if dice placement fails");
    }

    @Test
    public void testPlaceDiceFailureDueToInvalidFieldIndex() {
        // Test dice placement with invalid field indices
        assertFalse(flaps.placeDice(-1, 2, true), "Dice placement should fail for negative field index");
        assertFalse(flaps.placeDice(4, 2, true), "Dice placement should fail for out-of-bounds field index");

        // Verify position remains unchanged
        assertEquals(9, flaps.getCurrentPosition(), "Position should remain unchanged for invalid field index");
    }

    @Test
    public void testMovePartLimit() {
        // Simulate multiple successful placements to reach the limit
        when(mockField1.isSwitchActive()).thenReturn(false);
        for (int i = 0; i < 6; i++) {
            flaps.placeDice(0, 2, true);
        }

        // Verify position does not exceed 14
        assertEquals(14, flaps.getCurrentPosition(), "Position should not exceed 14");
    }
}
