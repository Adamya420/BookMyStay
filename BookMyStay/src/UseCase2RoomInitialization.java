/**
 * Book My Stay - Hotel Booking Management System
 *
 * Use Case 2: Basic Room Types & Static Availability
 * Demonstrates abstraction, inheritance, and simple availability tracking.
 *
 * @author Adamya
 * @version 2.1
 */

public class UseCase2RoomInitialization {

    public static void main(String[] args) {

        System.out.println("====================================");
        System.out.println("      Book My Stay Application      ");
        System.out.println("           Version 2.1              ");
        System.out.println("====================================\n");

        // Creating room objects (Polymorphism)
        Room single = new SingleRoom();
        Room doubleRoom = new DoubleRoom();
        Room suite = new SuiteRoom();

        // Static availability variables
        int singleAvailable = 10;
        int doubleAvailable = 7;
        int suiteAvailable = 3;

        // Display Single Room details
        System.out.println("---- Single Room Details ----");
        single.displayRoomDetails();
        System.out.println("Available Rooms: " + singleAvailable + "\n");

        // Display Double Room details
        System.out.println("---- Double Room Details ----");
        doubleRoom.displayRoomDetails();
        System.out.println("Available Rooms: " + doubleAvailable + "\n");

        // Display Suite Room details
        System.out.println("---- Suite Room Details ----");
        suite.displayRoomDetails();
        System.out.println("Available Rooms: " + suiteAvailable + "\n");

        System.out.println("Room information displayed successfully.");
    }
}