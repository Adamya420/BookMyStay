import java.util.*;

/**
 * Book My Stay
 * Use Case 6 - Reservation Confirmation & Room Allocation
 *
 * Demonstrates safe room allocation using Queue, HashMap, and Set.
 * Prevents double-booking by ensuring unique room IDs.
 *
 * @version 6.0
 */

public class UseCase6RoomAllocationService {

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println("        BOOK MY STAY APP         ");
        System.out.println("   Room Allocation Service v6.0  ");
        System.out.println("=================================\n");

        // Inventory initialization
        Inventory inventory = new Inventory(2, 2, 1);

        // Booking request queue
        Queue<Reservation> bookingQueue = new LinkedList<>();

        bookingQueue.add(new Reservation("Alice", "Single"));
        bookingQueue.add(new Reservation("Bob", "Double"));
        bookingQueue.add(new Reservation("Charlie", "Suite"));
        bookingQueue.add(new Reservation("David", "Single"));
        bookingQueue.add(new Reservation("Eva", "Suite"));

        // Set to track all allocated room IDs
        Set<String> allocatedRoomIDs = new HashSet<>();

        // Map to track allocated rooms by room type
        Map<String, Set<String>> allocatedRoomsByType = new HashMap<>();

        System.out.println("Processing booking requests...\n");

        while (!bookingQueue.isEmpty()) {

            Reservation request = bookingQueue.poll();
            String roomType = request.getRoomType();

            boolean available = false;

            if (roomType.equalsIgnoreCase("Single") && inventory.getSingle() > 0) {
                inventory.decrementSingle();
                available = true;
            }

            else if (roomType.equalsIgnoreCase("Double") && inventory.getDoubleRoom() > 0) {
                inventory.decrementDouble();
                available = true;
            }

            else if (roomType.equalsIgnoreCase("Suite") && inventory.getSuite() > 0) {
                inventory.decrementSuite();
                available = true;
            }

            if (available) {

                // Generate unique room ID
                String roomID = roomType.substring(0,1).toUpperCase() + UUID.randomUUID().toString().substring(0,5);

                // Ensure uniqueness
                while (allocatedRoomIDs.contains(roomID)) {
                    roomID = roomType.substring(0,1).toUpperCase() + UUID.randomUUID().toString().substring(0,5);
                }

                allocatedRoomIDs.add(roomID);

                allocatedRoomsByType.putIfAbsent(roomType, new HashSet<>());
                allocatedRoomsByType.get(roomType).add(roomID);

                System.out.println("Reservation Confirmed:");
                System.out.println("Guest: " + request.getGuestName());
                System.out.println("Room Type: " + roomType);
                System.out.println("Allocated Room ID: " + roomID);
                System.out.println();
            }

            else {
                System.out.println("Reservation Failed (No Availability): "
                        + request.getGuestName() + " requested " + roomType);
                System.out.println();
            }
        }

        System.out.println("Final Allocation Summary:");

        for (String type : allocatedRoomsByType.keySet()) {
            System.out.println(type + " Rooms Allocated: " + allocatedRoomsByType.get(type));
        }
    }
}