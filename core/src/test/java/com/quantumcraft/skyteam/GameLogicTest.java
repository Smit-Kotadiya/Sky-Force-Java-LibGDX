package com.quantumcraft.skyteam;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class GameLogicTest {
    private GameLogic gameLogic;
    private Airport mockAirport;
    private PlaneAngle mockAngle;
    private Engine mockEngine;
    private Breaks mockBreaks;
    private Flaps mockFlaps;
    private Wheels mockWheels;
    private Radio mockRadio;
    private Coffee mockCoffee;
    private Pilot mockPilot;
    private Copilot mockCopilot;

    @BeforeEach
    void setUp() {
        mockAirport = mock(Airport.class);
        mockAngle = mock(PlaneAngle.class);
        mockEngine = mock(Engine.class);
        mockBreaks = mock(Breaks.class);
        mockFlaps = mock(Flaps.class);
        mockWheels = mock(Wheels.class);
        mockRadio = mock(Radio.class);
        mockCoffee = mock(Coffee.class);
        mockPilot = mock(Pilot.class);
        mockCopilot = mock(Copilot.class);

        when(mockAirport.getApproach()).thenReturn(new ApproachTrack[7]);
        when(mockAngle.getAngle()).thenReturn(0);
        when(mockEngine.fieldsFilled()).thenReturn(true);
        when(mockAngle.fieldsFilled()).thenReturn(true);
        when(mockAngle.issafeAngle()).thenReturn(true);

        gameLogic = new GameLogic(
            mockAirport, mockAngle, mockEngine, mockBreaks,
            mockWheels, mockFlaps, mockRadio, mockCoffee,
            mockPilot, mockCopilot
        );
    }

    @Test
    void testGameInitialization() {
        assertNotNull(gameLogic, "GameLogic should initialize correctly.");
        assertFalse(gameLogic.gameOver, "Game should not be over at initialization.");
        assertFalse(gameLogic.gameWon, "Game should not be won at initialization.");
    }

    @Test
    void testRoundBegin() {
        gameLogic.roundBegin();

        assertEquals(0, gameLogic.roundNumber, "Round number should increment on round begin.");
        verify(mockAirport, times(1)).getDistancetoNearestPlane(0);
        verify(mockAngle, times(1)).getAngle();
    }

    @Test
    void testCheckConditions_AllSafe() {
        gameLogic.checkconditionds();

        assertFalse(gameLogic.gameOver, "Game should not be over when all conditions are safe.");
    }

    @Test
    void testCheckConditions_UnsafeAngle() {
        when(mockAngle.issafeAngle()).thenReturn(false);
        gameLogic.checkconditionds();

        assertTrue(gameLogic.gameOver, "Game should be over when the angle is unsafe.");
    }

    @Test
    void testCheckPlanesCondition_ClearTrack() {
        when(mockAirport.getcurrtrack()).thenReturn(new ApproachTrack());
        when(mockAirport.getcurrpos()).thenReturn(0);

        gameLogic.checkplanescondition();

        assertFalse(gameLogic.gameOver, "Game should not be over when tracks are clear.");
    }

    @Test
    void testCheckPlanesCondition_Collision() {
        ApproachTrack mockTrack = mock(ApproachTrack.class);
        when(mockTrack.isPlane()).thenReturn(true);
        when(mockAirport.getcurrtrack()).thenReturn(mockTrack);

        gameLogic.checkplanescondition();

        assertTrue(gameLogic.gameOver, "Game should be over when there is a plane on the track.");
    }

    @Test
    void testWinCheck_WinConditionMet() {
        when(mockAirport.getcurrpos()).thenReturn(6);
        when(mockAngle.getAngle()).thenReturn(0);
        when(mockBreaks.getAField(0).isSwitchActive()).thenReturn(true);
        when(mockFlaps.getAField(0).isSwitchActive()).thenReturn(true);
        when(mockWheels.getAField(0).isSwitchActive()).thenReturn(true);
        when(mockEngine.getAField(0).getFieldDiceValue()).thenReturn(2);
        when(mockEngine.getAField(1).getFieldDiceValue()).thenReturn(3);

        gameLogic.winCheck();

        assertTrue(gameLogic.gameWon, "Game should be won when all win conditions are met.");
    }

    @Test
    void testWinCheck_WinConditionNotMet() {
        when(mockAirport.getcurrpos()).thenReturn(6);
        when(mockAngle.getAngle()).thenReturn(10); // Invalid angle
        when(mockEngine.getAField(0).getFieldDiceValue()).thenReturn(4);
        when(mockEngine.getAField(1).getFieldDiceValue()).thenReturn(4); // Too high speed

        gameLogic.winCheck();

        assertFalse(gameLogic.gameWon, "Game should not be won when win conditions are not met.");
    }
}
