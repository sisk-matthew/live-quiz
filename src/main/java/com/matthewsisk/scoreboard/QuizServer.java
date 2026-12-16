package com.matthewsisk.scoreboard;

import io.grpc.Server;
import io.grpc.ServerBuilder;

public class QuizServer {
    public static void main(String[] args) throws Exception {

        RoomManager roomManager = new RoomManager();

        Server server = ServerBuilder
            .forPort(50051)
            .addService(new QuizServiceImpl(roomManager))
            .build();

        server.start();

        System.out.println("Server started");

        server.awaitTermination();
    }
}
