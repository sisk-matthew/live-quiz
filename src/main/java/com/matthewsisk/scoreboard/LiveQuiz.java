package com.matthewsisk.scoreboard;

public class LiveQuiz {
    
    private Question currQuestion;

    public void setCurrQuestion(Question currQuestion) {
        this.currQuestion = currQuestion;
    }

    public Question getCurrQuestion() {
        return currQuestion;
    }

    private boolean isAnswerCorrect(String teamAnswer){
        return Character.toUpperCase(teamAnswer.charAt(0)) == 
        Character.toUpperCase(currQuestion.getAnswer().charAt(0));
    }

    private boolean isAnswerExact(String teamAnswer){
        
        return teamAnswer.equalsIgnoreCase(currQuestion.getAnswer());
    }

    public void scoreAnswer(Team team, String teamAnswer){

        if (!teamAnswer.isEmpty()) {

            if (isAnswerExact(teamAnswer)){
                team.addPoints();
                team.addPoints();
            }

            else if (isAnswerCorrect(teamAnswer)){
                team.addPoints();
            }
        }
        
    }

}
