package com.matthewsisk.scoreboard;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class LiveQuizTest {

    @Test
    public void testCurrentQuestion() {
        Question question1 = new Question("Who wrote Yesterday", "Paul McCartney");
        Question question2 = new Question("Who was the youngest Beatle", "George Harrison");

        LiveQuiz liveQuiz = new LiveQuiz();

        liveQuiz.setCurrQuestion(question1);
        Question currQuestion = liveQuiz.getCurrQuestion();

        assertEquals(question1, currQuestion);

        liveQuiz.setCurrQuestion(question2);
        currQuestion = liveQuiz.getCurrQuestion();

        assertEquals(question2, currQuestion);
    }

    @Test
    public void testScoreAnswer(){
        Question question1 = new Question("What was the last recorded Beatles song?", "I Me Mine");
        LiveQuiz liveQuiz = new LiveQuiz();
        liveQuiz.setCurrQuestion(question1);

        Team team = new Team("All Starr Band");
        assertEquals(0, team.getScore());

        liveQuiz.scoreAnswer(team, "I Me Mane");
        assertEquals(1, team.getScore());

        liveQuiz.scoreAnswer(team, "I Me Mine");
        assertEquals(3, team.getScore());

    }
    
}
