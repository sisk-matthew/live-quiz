package com.matthewsisk.scoreboard;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class RoomTest {

    @Test 
    public void testCreateTwoIndependentScoreboards() {
        Room room1 = new Room(0);
        Room room2 = new Room(1);
        Team team1 = new Team("Wings");

        room1.getScoreboard().addTeam(team1);

        assertTrue(room1.getScoreboard().getTeamList().contains(team1));
        assertFalse(room2.getScoreboard().getTeamList().contains(team1));

    }
    
}
