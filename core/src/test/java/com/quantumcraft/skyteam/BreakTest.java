package com.quantumcraft.skyteam;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class BreakTest {

    private Breaks breaks;
    private Field mockField1;
    private Field mockField2;
    private Field mockField3;

    @BeforeEach
    public void setUp() {
        breaks = new Breaks();

        // Mocking the Field class
        mockField1 = mock(Field.class);
        mockField2 = mock(Field.class);
        mockField3 = mock(Field.class);

        // Simulating behaviors for the mocked fields
        when(mockField1.isSwitchActive()).thenReturn(false);
        when(mockField2.isSwitchActive()).thenReturn(false);
        when(mockField3.isSwitchActive()).thenReturn(false);

        // Injecting mocks into the breaks object
        Field[] mockFields = {mockField1, mockField2, mockField3};
        Field[] breaksFields = breaks.getFields();
        for (int i = 0; i < breaksFields.length; i++) {
            breaksFields[i] = mockFields[i];
        }
    }

    @Test
    public void testPlaceDiceValid() {
        // Test placing dice on valid fields and check position
        assertTrue(breaks.placeDice(0, 2, true), "Dice should be placed successfully on field 0");
        assertTrue(breaks.placeDice(1, 4, true), "Dice should be placed successfully on field 1");
        assertTrue(breaks.placeDice(2, 6, true), "Dice should be placed successfully on field 2");

        // Ensure that current position has increased after dice placement
        System.out.println(breaks.getCurrentPosition());
        assertEquals(3, breaks.getCurrentPosition(), "Current position should be 3 after placing dice on all fields");
    }

    @Test
    public void testPlaceDiceInvalidFieldIndex() {
        // Test placing dice on invalid field indexes
        assertFalse(breaks.placeDice(-1, 5, true), "Placing dice on field -1 should fail");
        assertFalse(breaks.placeDice(3, 6, true), "Placing dice on field 3 should fail");
    }

    @Test
    public void testMovePartAfterDicePlacement() {
        // Ensure that the current position moves correctly
        breaks.placeDice(0, 2, true); // First field
        assertEquals(1, breaks.getCurrentPosition(), "Current position should be 1 after placing dice on field 0");

        breaks.placeDice(1, 4, true); // Second field
        assertEquals(2, breaks.getCurrentPosition(), "Current position should be 2 after placing dice on field 1");

        breaks.placeDice(2, 6, true); // Third field
        assertEquals(3, breaks.getCurrentPosition(), "Current position should be 3 after placing dice on field 2");
    }
}
