package com.matthewsisk.scoreboard;

import io.grpc.Server;
import io.grpc.ServerBuilder;

public class QuizServer {
    public static void main(String[] args) throws Exception {

        Scoreboard scoreboard = new Scoreboard();
        LiveQuiz liveQuiz = new LiveQuiz();

        Question question = new Question("What was the Beatles first album called?", "Please Please Me");

        liveQuiz.setCurrQuestion(question);

        Server server = ServerBuilder
            .forPort(50051)
            .addService(new QuizServiceImpl(scoreboard, liveQuiz))
            .build();

        server.start();

        System.out.println("Server started");

        server.awaitTermination();
    }
}
