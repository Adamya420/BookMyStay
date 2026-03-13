import java.util.LinkedList;
import java.util.Queue;

/**
 * Book My Stay
 * Use Case 5 - Booking Request Queue
 *
 * Demonstrates First-Come-First-Served booking request handling.
 *
 * @version 5.0
 */

public class UseCase5BookingRequestQueue {

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println("        BOOK MY STAY APP         ");
        System.out.println("   Booking Request Queue v5.0    ");
        System.out.println("=================================\n");

        // Create booking request queue
        Queue<Reservation> bookingQueue = new LinkedList<>();

        // Incoming booking requests
        Reservation r1 = new Reservation("Alice", "Single Room");
        Reservation r2 = new Reservation("Bob", "Double Room");
        Reservation r3 = new Reservation("Charlie", "Suite Room");
        Reservation r4 = new Reservation("David", "Single Room");

        // Add requests to queue (FIFO)
        bookingQueue.add(r1);
        bookingQueue.add(r2);
        bookingQueue.add(r3);
        bookingQueue.add(r4);

        System.out.println("Booking requests received and added to queue.\n");

        // Display queue contents
        System.out.println("Current Booking Request Queue:");

        for (Reservation r : bookingQueue) {
            r.displayReservation();
        }

        System.out.println("\nRequests will be processed in FIFO order.");
        System.out.println("No room allocation performed at this stage.");
    }
}