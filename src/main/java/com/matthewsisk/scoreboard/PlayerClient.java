package com.matthewsisk.scoreboard;

import java.util.Scanner;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

public class PlayerClient {
    ManagedChannel channel = ManagedChannelBuilder
        .forAddress("localhost", 50051)
        .usePlaintext()
        .build();

    QuizServiceGrpc.QuizServiceBlockingStub stub = QuizServiceGrpc.newBlockingStub(channel);

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PlayerClient pClient = new PlayerClient();

        System.out.print("Enter team name: ");
        String teamName = scanner.nextLine();

        AddTeamRequest addTeamRequest = AddTeamRequest.newBuilder()
            .setTeamName(teamName).build();

        AddTeamResponse addTeamResponse = pClient.stub.addTeam(addTeamRequest);
        System.out.println(addTeamResponse.getAccepted());

        System.out.print("Enter your answer: ");
        String teamAnswer = scanner.nextLine();

        SubmitAnswerRequest submitAnswerRequest = SubmitAnswerRequest.newBuilder()
            .setTeamName(teamName).setTeamAnswer(teamAnswer).build();

        SubmitAnswerResponse submitAnswerResponse = pClient.stub.submitAnswer(submitAnswerRequest);
        System.out.println(submitAnswerResponse);
    }

}

