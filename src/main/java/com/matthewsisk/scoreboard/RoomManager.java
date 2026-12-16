package com.matthewsisk.scoreboard;

import java.util.HashMap;
import java.util.Map;

public class RoomManager {

    private Map<Integer, Room> hallway = new HashMap<>();
    private int nextRoomID = 0;

    public boolean addRoom(Room room) {
        if (!hallway.containsKey(room.getRoomID())){
            hallway.put(room.getRoomID(), room);
            return true;
        }
        else {
            return false;
        }
    }

    public Room getRoom(int roomID) {
        return hallway.get(roomID);
    }

    public Room createRoom() {

        while (hallway.containsKey(nextRoomID)) {
            nextRoomID++;
        }

        Room room = new Room(nextRoomID);
        nextRoomID++;

        addRoom(room);

        return room;
    }


}