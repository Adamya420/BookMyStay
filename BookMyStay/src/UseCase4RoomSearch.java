/**
 * Book My Stay - Hotel Booking Management System
 *
 * Use Case 4: Room Search & Availability Check
 * Demonstrates read-only search functionality on inventory.
 *
 * @author Adamya
 * @version 4.0
 */

public class UseCase4RoomSearch {

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println("        BOOK MY STAY APP         ");
        System.out.println("     Room Search - Version 4.0   ");
        System.out.println("=================================\n");

        // Create room domain objects
        Room singleRoom = new SingleRoom();
        Room doubleRoom = new DoubleRoom();
        Room suiteRoom = new SuiteRoom();

        // Centralized inventory
        Inventory inventory = new Inventory(5, 0, 2);

        System.out.println("Available Rooms:\n");

        // Defensive check - show only rooms with availability

        if (inventory.getSingleRooms() > 0) {
            System.out.println("---- Single Room ----");
            singleRoom.displayRoomDetails();
            System.out.println("Available: " + inventory.getSingleRooms());
            System.out.println();
        }

        if (inventory.getDoubleRooms() > 0) {
            System.out.println("---- Double Room ----");
            doubleRoom.displayRoomDetails();
            System.out.println("Available: " + inventory.getDoubleRooms());
            System.out.println();
        }

        if (inventory.getSuiteRooms() > 0) {
            System.out.println("---- Suite Room ----");
            suiteRoom.displayRoomDetails();
            System.out.println("Available: " + inventory.getSuiteRooms());
            System.out.println();
        }

        System.out.println("Search completed successfully.");
        System.out.println("Note: Inventory state remains unchanged.");
    }
}