package com.matthewsisk.scoreboard;

import java.util.Scanner;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

public class QuizClient {
    

    public static void main(String[] args) {
        ManagedChannel channel = ManagedChannelBuilder
                .forAddress("localhost", 50051)
                .usePlaintext()
                .build();

        QuizServiceGrpc.QuizServiceBlockingStub stub = QuizServiceGrpc.newBlockingStub(channel);
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to Live Quiz!\n\n1. Host a quiz\n2. Join a quiz\n\nSelect an option: ");
        String clientTypeChoice = scanner.nextLine();

        switch (clientTypeChoice) {
            case "1":
                // Hosting
                System.out.println("Hosting...");

                HostClient hClient = new HostClient(stub);

                hClient.host();

                break;
            case "2":
                // Joining
                System.out.println("Joining...");

                PlayerClient pClient = new PlayerClient(scanner, stub);

                pClient.play();
                break;

            default:
                System.out.println("Invalid choice");
                break;
        }

    }
}
