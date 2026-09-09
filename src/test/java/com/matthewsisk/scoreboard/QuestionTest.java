package com.matthewsisk.scoreboard;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class QuestionTest {
    
    @Test
    public void testQuestionCreation(){
         Question question = new Question("Who is the oldest Beatle?", "Ringo Starr");

         assertEquals("Who is the oldest Beatle?", question.getQuestion());
         assertEquals("Ringo Starr", question.getAnswer());
    }
}
