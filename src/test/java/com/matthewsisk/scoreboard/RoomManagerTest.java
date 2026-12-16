package com.matthewsisk.scoreboard;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class RoomManagerTest {

    @Test
    public void testAddRooms() {
        RoomManager roomManager = new RoomManager();
        Room room1 = new Room(0);
        Room room1Duplicate = new Room(0);
        Room room2 = new Room(1);

        boolean originalAddedRoom = roomManager.addRoom(room1);
        boolean duplicateAddedRoom = roomManager.addRoom(room1Duplicate);
        roomManager.addRoom(room2);

        assertEquals(room1, roomManager.getRoom(0));
        assertEquals(room2, roomManager.getRoom(1));
        assertNull(roomManager.getRoom(2));
        assertTrue(originalAddedRoom);
        assertFalse(duplicateAddedRoom);
    }

    @Test 
    public void testCreateRoom() { 
        
        RoomManager roomManager = new RoomManager();
        Room room1 = roomManager.createRoom();
        Room room2 = roomManager.createRoom();

        assertNotEquals(room1.getRoomID(), room2.getRoomID());

        assertSame(room1, roomManager.getRoom(room1.getRoomID()));
        assertSame(room2, roomManager.getRoom(room2.getRoomID()));
    }

    @Test 
    public void testCreateRoomSkipsExistingID(){ 
        RoomManager roomManager = new RoomManager();

        Room room1 = new Room(0);
        roomManager.addRoom(room1);

        Room room2 = roomManager.createRoom();

        assertEquals(0, room1.getRoomID());
        assertEquals(1, room2.getRoomID());

        assertSame(room1, roomManager.getRoom(room1.getRoomID()));
        assertSame(room2, roomManager.getRoom(room2.getRoomID()));



    }
    
}
