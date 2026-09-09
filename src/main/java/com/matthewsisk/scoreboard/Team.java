package com.matthewsisk.scoreboard;

public class Team {
    
    private String teamName;
    private int score;
    
    public Team(String teamName){
        this.teamName = teamName;
        score = 0; // Not necessary. All ints automatically set to 0.
    }

    public String getTeamName(){
        return teamName;
    }

    public int getScore(){
        return score;
    }

    public void addPoints(){
        score += 1;
    }
}
