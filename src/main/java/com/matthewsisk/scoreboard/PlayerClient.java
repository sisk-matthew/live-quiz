package com.matthewsisk.scoreboard;

import java.util.Scanner;

public class PlayerClient {

    private Scanner scanner;
    private QuizServiceGrpc.QuizServiceBlockingStub stub;

    public PlayerClient(
            Scanner scanner,
            QuizServiceGrpc.QuizServiceBlockingStub stub) {
        this.scanner = scanner;
        this.stub = stub;
    }

    public void play() {

        int joiningRoomId;
        String teamName;

        while (true) {

            System.out.println("Enter Room ID: ");
            joiningRoomId = Integer.parseInt(scanner.nextLine());

            JoinRoomRequest joinRoomRequest = JoinRoomRequest.newBuilder()
                    .setRoomId(joiningRoomId)
                    .build();

            JoinRoomResponse joinRoomResponse = stub.joinRoom(joinRoomRequest);

            if (!joinRoomResponse.getAccepted()) {
                System.out.println("Room does not exist. Please try again.");
                continue;
            }

            System.out.println("Successfully joined room " + joiningRoomId + "!");
            break;

        }

        while (true) {

            System.out.print("Enter team name: ");
            teamName = scanner.nextLine();

            if (teamName.isBlank()) {
                System.out.println("You need to call your team SOMETHING!");
                continue;
            }

            AddTeamRequest addTeamRequest = AddTeamRequest.newBuilder()
                    .setTeamName(teamName)
                    .setRoomId(joiningRoomId)
                    .build();

            AddTeamResponse addTeamResponse = stub.addTeam(addTeamRequest);

            if (!addTeamResponse.getAccepted()) {
                // TODO: Return specific rejection reasons using a protobuf enum.
                System.out.println("Room does not exist or team name is already taken.");
                continue;
            }

            

            System.out.println(teamName + " successfully registered!");

            break;
        }

        System.out.print("Enter your answer: ");
        String teamAnswer = scanner.nextLine();

        SubmitAnswerRequest submitAnswerRequest = SubmitAnswerRequest.newBuilder()
                .setTeamName(teamName)
                .setTeamAnswer(teamAnswer)
                .setRoomId(joiningRoomId)
                .build();

        SubmitAnswerResponse submitAnswerResponse = stub.submitAnswer(submitAnswerRequest);
        System.out.println(submitAnswerResponse);
    }

}
