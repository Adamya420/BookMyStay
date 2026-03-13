/**
 * Abstract class representing a generic hotel room.
 * Defines common attributes shared by all room types.
 *
 * @author Adamya
 * @version 2.0
 */

abstract class Room {

    // Encapsulated attributes
    protected String roomType;
    protected int beds;
    protected double size;
    protected double price;

    // Constructor
    public Room(String roomType, int beds, double size, double price) {
        this.roomType = roomType;
        this.beds = beds;
        this.size = size;
        this.price = price;
    }

    // Method to display room details
    public void displayRoomDetails() {
        System.out.println("Room Type: " + roomType);
        System.out.println("Beds: " + beds);
        System.out.println("Size: " + size + " sq ft");
        System.out.println("Price per Night: ₹" + price);
    }
}
