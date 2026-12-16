package com.matthewsisk.scoreboard;

import io.grpc.stub.StreamObserver;

public class QuizServiceImpl extends QuizServiceGrpc.QuizServiceImplBase  {

    private RoomManager roomManager;

    public QuizServiceImpl(RoomManager roomManager) {
        this.roomManager = roomManager;
    }

    @Override
    public void addTeam(
        AddTeamRequest request,
        StreamObserver<AddTeamResponse> responseObserver
    ) {
        AddTeamResponse response;
        String teamName = request.getTeamName();

        int roomId = request.getRoomId();

        Room room = roomManager.getRoom(roomId);
        

        if (room == null || room.getScoreboard().getTeamByName(teamName) != null){
            response = AddTeamResponse.newBuilder()
                .setAccepted(false)
                .build();
        }

        else {
            Team team = new Team(teamName);
            room.getScoreboard().addTeam(team);

            response = AddTeamResponse.newBuilder()
                .setAccepted(true)
                .build();
        }

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @Override
    public void submitAnswer(
        SubmitAnswerRequest request,
        StreamObserver<SubmitAnswerResponse> responseObserver
    ) {
        SubmitAnswerResponse response;
        Integer score;
        String teamName = request.getTeamName();
        String teamAnswer = request.getTeamAnswer();

        int roomId = request.getRoomId();

        Room room = roomManager.getRoom(roomId);

        if (room == null) {
            response = SubmitAnswerResponse.newBuilder()
                .setAccepted(false)
                .build();

            responseObserver.onNext(response);
            responseObserver.onCompleted();
            return;
        }

        Team team = room.getScoreboard().getTeamByName(teamName);

        if (team == null || room.getLiveQuiz().getCurrQuestion() == null) {
            response = SubmitAnswerResponse.newBuilder()
            .setAccepted(false)
            .build();
        }

        else {
            room.getLiveQuiz().scoreAnswer(team, teamAnswer);
            score = team.getScore();

            response = SubmitAnswerResponse.newBuilder()
                .setAccepted(true)
                .setTeamScore(score)
                .build();
        }

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @Override
    public void createRoom(
        CreateRoomRequest request, 
        StreamObserver<CreateRoomResponse> responseObserver
    ) {
        CreateRoomResponse response;
        Room room = roomManager.createRoom();

        response = CreateRoomResponse.newBuilder()
            .setRoomId(room.getRoomID())
            .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
        
    }

    @Override
    public void joinRoom(
        JoinRoomRequest request, 
        StreamObserver<JoinRoomResponse> responseObserver
    ) {
        JoinRoomResponse response;
        int roomId = request.getRoomId();

        Room room = roomManager.getRoom(roomId);

        response = JoinRoomResponse.newBuilder()
            .setAccepted(room != null)
            .build();
    
        responseObserver.onNext(response);
        responseObserver.onCompleted();
        
    }

    
    
}
