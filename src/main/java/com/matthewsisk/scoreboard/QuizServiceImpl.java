package com.matthewsisk.scoreboard;

import io.grpc.stub.StreamObserver;

public class QuizServiceImpl extends QuizServiceGrpc.QuizServiceImplBase  {

    private Scoreboard scoreboard;
    private LiveQuiz liveQuiz;

    public QuizServiceImpl(Scoreboard scoreboard, LiveQuiz liveQuiz) {
        this.scoreboard = scoreboard;
        this.liveQuiz = liveQuiz;
    }

    @Override
    public void addTeam(
        AddTeamRequest request,
        StreamObserver<AddTeamResponse> responseObserver
    ) {
        AddTeamResponse response;
        String teamName = request.getTeamName();

        if (scoreboard.getTeamByName(teamName) != null){
            response = AddTeamResponse.newBuilder()
                .setAccepted(false)
                .build();
        }

        else {
            Team team = new Team(teamName);
            scoreboard.addTeam(team);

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
        
        Team team = scoreboard.getTeamByName(teamName);

        if (team == null) {
            response = SubmitAnswerResponse.newBuilder()
            .setAccepted(false)
            .build();
        }

        else {
            liveQuiz.scoreAnswer(team, teamAnswer);
            score = team.getScore();

            response = SubmitAnswerResponse.newBuilder()
                .setAccepted(true)
                .setTeamScore(score)
                .build();
        }

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
    
}
