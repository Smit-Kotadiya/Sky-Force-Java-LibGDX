package com.quantumcraft.skyteam;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class AirportTest {

    @Test
    void testInitialization() {
        Airport airport = new Airport();
        assertEquals("YUL - Montreal-Tredeau", airport.name, "Airport name should be initialized correctly.");
        assertEquals(7, airport.getApproach().length, "Approach track array size should be 7.");
    }

    @Test
    void testFindNearestPlane() {
        Airport airport = new Airport();
        airport.findNearestPlane();
        ApproachTrack nearestPlane = airport.getNearestPlane();
        assertNull(nearestPlane, "Nearest plane should be null if no planes are on the track.");
    }

    @Test
    void testGetDistanceToNearestPlane() {
        Airport airport = new Airport();
        airport.findNearestPlane();
        String result = airport.getDistancetoNearestPlane(0);
        assertEquals("Runway is Clear for Landing", result, "Distance to nearest plane should indicate a clear runway.");
    }

    @Test
    void testSetApproach() {
        Airport airport = new Airport();
        airport.setapproach(3);
        assertEquals(0, airport.getapproachplanes(2), "Plane should be removed from the specified position.");
    }

    @Test
    void testAdvanceTrack() {
        Airport airport = new Airport();
        boolean result = airport.advanceTrack(1, 2);
        assertTrue(result, "Track should be advanceable if no plane exists in the path.");
    }

    @Test
    void testCurrentPosition() {
        Airport airport = new Airport();
        airport.setcurrpos(2);
        assertEquals(2, airport.getcurrpos(), "Current position should be updated correctly.");
    }

    @Test
    void testGetApproachTrack() {
        Airport airport = new Airport();
        ApproachTrack track = airport.getATrack(0);
        assertNotNull(track, "Approach track at index 0 should not be null.");
    }
}
