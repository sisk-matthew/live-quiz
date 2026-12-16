package com.matthewsisk.scoreboard;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.Server;
import io.grpc.ServerBuilder;

public class GrpcIntegrTest {
    
    @Test 
    public void GrpcTester() throws Exception{

        RoomManager roomManager = new RoomManager();

        Server server = ServerBuilder
            .forPort(0)
            .addService(new QuizServiceImpl(roomManager))
            .build();

        server.start();

        int port = server.getPort();
        ManagedChannel channel = ManagedChannelBuilder
            .forAddress("localhost", port)
            .usePlaintext()
            .build();

        QuizServiceGrpc.QuizServiceBlockingStub stub = QuizServiceGrpc.newBlockingStub(channel);

        CreateRoomRequest createRoomRequest = CreateRoomRequest.newBuilder()
            .build();

        CreateRoomResponse createRoomResponse = stub.createRoom(createRoomRequest);
        
        int roomId = createRoomResponse.getRoomId();

        Question question = new Question("What was the Beatles first album called?", "Please Please Me");

        roomManager.getRoom(roomId).getLiveQuiz().setCurrQuestion(question);

        JoinRoomRequest joinRoomRequest = JoinRoomRequest.newBuilder()
            .setRoomId(roomId).build();

        JoinRoomResponse joinRoomResponse = stub.joinRoom(joinRoomRequest);

        AddTeamRequest addTeamRequest = AddTeamRequest.newBuilder()
            .setTeamName("Wings").setRoomId(roomId).build();

        AddTeamResponse addTeamResponse = stub.addTeam(addTeamRequest);

        assertEquals(true, addTeamResponse.getAccepted());

        SubmitAnswerRequest submitAnswerRequest = SubmitAnswerRequest.newBuilder()
            .setTeamName("Wings").setTeamAnswer("Please please me").setRoomId(roomId).build();

        SubmitAnswerResponse submitAnswerResponse = stub.submitAnswer(submitAnswerRequest);

        assertEquals(true, submitAnswerResponse.getAccepted());
        assertEquals(2, submitAnswerResponse.getTeamScore());
        assertTrue(joinRoomResponse.getAccepted());

        server.shutdown();
        channel.shutdown();

    }
}
