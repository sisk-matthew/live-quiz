package com.matthewsisk.scoreboard;

public class HostClient {

    private QuizServiceGrpc.QuizServiceBlockingStub stub;

    public HostClient(
            QuizServiceGrpc.QuizServiceBlockingStub stub) {
        this.stub = stub;
    }

    public void host() {
        CreateRoomRequest createRoomRequest = CreateRoomRequest.newBuilder()
                .build();

        CreateRoomResponse createRoomResponse = stub.createRoom(createRoomRequest);

        int roomId = createRoomResponse.getRoomId();

        System.out.println("Room " + roomId + " created successfully!");
    }

}
