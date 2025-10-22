package com.pluralsight;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RoomTest {

    @Test
    public void checkIn_IsOccupiedIsDirtyChange_ChangeToTrue(){
        //Arrange
        Room room = new Room(2,100);
        boolean expectedOccupied = true;
        boolean expectedDirty = true;

        //Act
        room.checkIn();

        //Assert
        boolean actualOccupied = room.isOccupied();
        boolean actualDirty = room.isDirty();
    }

    @Test
    public void checkOut_IsOccupiedChange_ChangeToFalse(){
        //Arrange
        Room room1 = new Room(1,75);
        boolean expectedOccupied = false;

        //Act
        room1.checkIn();

        //Assert
        boolean actualOccupied = room1.isOccupied();
        assertEquals(expectedOccupied, actualOccupied);
    }

    @Test
    public void checkIn_RoomWasPreviouslyUsed_RoomIsNotOccupied() {
        // Arrange
        Room room = new Room(2, 100.0);
        room.checkIn();
        room.checkOut();

        // Act
        room.checkIn();

        // Assert
        assertFalse(room.isOccupied());
    }

    @Test
    public void cleanRoom_RoomIsOccupied_RoomRemainsDirty() {
        // Arrange
        Room room = new Room(2, 100.0);
        room.checkIn();

        // Act
        room.cleanRoom();

        // Assert
        assertTrue(room.isOccupied());
        assertTrue(room.isDirty());
    }

    @Test
    public void cleanRoom_RoomWasPreviouslyUsed_RoomIsNotDirty() {
        // Arrange
        Room room = new Room(1, 50.0);
        room.checkIn();
        room.checkOut();

        // Act
        room.cleanRoom();

        // Assert
        assertFalse(room.isDirty());
    }

}





