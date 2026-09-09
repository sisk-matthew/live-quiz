package com.matthewsisk.scoreboard;

public class Question {

    private String qText;
    private String aText;
    
    public Question(String qText, String aText){
        this.qText = qText;
        this.aText = aText;
    }

    public String getQuestion(){
        return qText;
    }

    public String getAnswer(){
        return aText;
    }

}
