package com.matthewsisk.scoreboard;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.Server;
import io.grpc.ServerBuilder;

public class GrpcIntegrTest {
    
    @Test 
    public void GrpcTester() throws Exception{

        Scoreboard scoreboard = new Scoreboard();
        LiveQuiz liveQuiz = new LiveQuiz();

        Server server = ServerBuilder
            .forPort(0)
            .addService(new QuizServiceImpl(scoreboard, liveQuiz))
            .build();

        server.start();

        int port = server.getPort();
        ManagedChannel channel = ManagedChannelBuilder
            .forAddress("localhost", port)
            .usePlaintext()
            .build();

        QuizServiceGrpc.QuizServiceBlockingStub stub = QuizServiceGrpc.newBlockingStub(channel);

        Question question = new Question("What was the Beatles first album called?", "Please Please Me");

        liveQuiz.setCurrQuestion(question);

        AddTeamRequest addTeamRequest = AddTeamRequest.newBuilder()
            .setTeamName("Wings").build();

        AddTeamResponse addTeamResponse = stub.addTeam(addTeamRequest);

        assertEquals(true, addTeamResponse.getAccepted());

        SubmitAnswerRequest submitAnswerRequest = SubmitAnswerRequest.newBuilder()
            .setTeamName("Wings").setTeamAnswer("Please please me").build();

        SubmitAnswerResponse submitAnswerResponse = stub.submitAnswer(submitAnswerRequest);

        assertEquals(true, submitAnswerResponse.getAccepted());
        assertEquals(2, submitAnswerResponse.getTeamScore());

        server.shutdown();
        channel.shutdown();

    }
}
