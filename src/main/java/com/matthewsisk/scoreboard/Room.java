package com.matthewsisk.scoreboard;

public class Room {
    private int roomID;
    private Scoreboard scoreboard;
    private LiveQuiz liveQuiz;

    public Room(int roomID){
        this.scoreboard = new Scoreboard();
        this.liveQuiz = new LiveQuiz();
        this.roomID = roomID;
    }

    public LiveQuiz getLiveQuiz() {
        return liveQuiz;
    }

    public Scoreboard getScoreboard() {
        return scoreboard;
    }

    public int getRoomID() {
        return roomID;
    }
}
