package com.quantumcraft.skyteam;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ApproachTrackTest {

    @Test
    void testSetApproachTrack() {
        ApproachTrack track = new ApproachTrack();
        track.setApproachTrack(true, 2, false);

        assertTrue(track.isPlane(), "Track should have planes after being set.");
        assertEquals(2, track.getPlanes(), "Number of planes should be correctly set.");
        assertFalse(track.atAirport(), "Track should not be marked as at the airport.");
    }

    @Test
    void testRemovePlane() {
        ApproachTrack track = new ApproachTrack();
        track.setApproachTrack(true, 3, false);
        track.removePlane();

        assertEquals(2, track.getPlanes(), "Planes count should decrease after removing one.");
        assertTrue(track.isPlane(), "Track should still have planes after removing one.");
    }

    @Test
    void testRemovePlaneUntilEmpty() {
        ApproachTrack track = new ApproachTrack();
        track.setApproachTrack(true, 1, false);
        track.removePlane();

        assertEquals(0, track.getPlanes(), "Planes count should be 0 after removing all planes.");
        assertFalse(track.isPlane(), "Track should have no planes after all are removed.");
    }

    @Test
    void testRemovePlaneWhenEmpty() {
        ApproachTrack track = new ApproachTrack();
        track.setApproachTrack(false, 0, false);
        track.removePlane();

        assertEquals(0, track.getPlanes(), "Planes count should remain 0 when removing from an empty track.");
        assertFalse(track.isPlane(), "Track should still indicate no planes.");
    }

    @Test
    void testAtAirport() {
        ApproachTrack track = new ApproachTrack();
        track.setApproachTrack(true, 1, true);

        assertTrue(track.atAirport(), "Track should be marked as at the airport.");
    }
}
