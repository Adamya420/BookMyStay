/**
 * Book My Stay - Hotel Booking Management System
 *
 * Use Case 2: Basic Room Types & Static Availability
 * Demonstrates abstraction, inheritance, and static availability variables.
 *
 * @author Adamya
 * @version 2.1
 */

public class UseCase2RoomInitialization {

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println("        BOOK MY STAY APP         ");
        System.out.println("           Version 2.1           ");
        System.out.println("=================================\n");

        // Creating room objects using polymorphism
        Room singleRoom = new SingleRoom();
        Room doubleRoom = new DoubleRoom();
        Room suiteRoom = new SuiteRoom();

        // Static availability variables
        int singleAvailability = 10;
        int doubleAvailability = 6;
        int suiteAvailability = 3;

        // Display Single Room
        System.out.println("----- SINGLE ROOM -----");
        singleRoom.displayRoomDetails();
        System.out.println("Available Rooms: " + singleAvailability + "\n");

        // Display Double Room
        System.out.println("----- DOUBLE ROOM -----");
        doubleRoom.displayRoomDetails();
        System.out.println("Available Rooms: " + doubleAvailability + "\n");

        // Display Suite Room
        System.out.println("----- SUITE ROOM -----");
        suiteRoom.displayRoomDetails();
        System.out.println("Available Rooms: " + suiteAvailability + "\n");

        System.out.println("Room information displayed successfully.");
    }
}
