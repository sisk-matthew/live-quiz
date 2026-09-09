package com.matthewsisk.scoreboard;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.List;

import org.junit.jupiter.api.Test;

public class ScoreboardTest {
     
    @Test
    public void testAddingTeamToScoreboard(){
        Team team = new Team("Wings");
        Scoreboard scoreboard = new Scoreboard();

        scoreboard.addTeam(team);

        assertEquals(1, scoreboard.getTeamCount());
    }

    @Test
    public void testGetTeamByName(){
        Team team = new Team("Plastic Ono Band");
        Scoreboard scoreboard = new Scoreboard();

        scoreboard.addTeam(team);

        Team successfulTeamRetrieved = scoreboard.getTeamByName("Plastic Ono Band");
        Team failedTeamRetrieved = scoreboard.getTeamByName("Beady Eye");

        assertEquals("Plastic Ono Band", successfulTeamRetrieved.getTeamName());
        assertNull(failedTeamRetrieved);

    }
}
