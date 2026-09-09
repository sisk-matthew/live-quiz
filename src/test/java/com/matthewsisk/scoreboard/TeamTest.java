package com.matthewsisk.scoreboard;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class TeamTest {
    
    @Test
    public void testTeamCreation(){
        Team team = new Team("Multi Gens");

        assertEquals("Multi Gens", team.getTeamName());
        assertEquals(0, team.getScore());
    }

    @Test
    public void testAddPoints(){
        Team team = new Team("Multi Gens");
        assertEquals(0, team.getScore());

        team.addPoints();
        assertEquals(1, team.getScore());
    }


}
