package com.matthewsisk.scoreboard;

import java.util.ArrayList;
import java.util.List;

public class Scoreboard {
    
    private List<Team> teamList;

    public Scoreboard(){
        teamList = new ArrayList<>();
    }

    public void addTeam(Team team){
        teamList.add(team); 
    }

    public List<Team> getTeamList() {
        return teamList;
    }

    public int getTeamCount() {
        return teamList.size();
    }

    public Team getTeamByName(String teamName) {

        for (Team team : teamList) {
            if (team.getTeamName().equals(teamName)) {
                return team;
            }
        }

        return null;
    }
    
}
