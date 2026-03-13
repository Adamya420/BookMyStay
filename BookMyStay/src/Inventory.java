/**
 * Inventory class holds the availability state of all room types.
 * This acts as the centralized inventory manager.
 *
 * @version 4.0
 */

class Inventory {

    private int singleRooms;
    private int doubleRooms;
    private int suiteRooms;

    public Inventory(int singleRooms, int doubleRooms, int suiteRooms) {
        this.singleRooms = singleRooms;
        this.doubleRooms = doubleRooms;
        this.suiteRooms = suiteRooms;
    }

    // Read-only getters (no setters to protect state)

    public int getSingleRooms() {
        return singleRooms;
    }

    public int getDoubleRooms() {
        return doubleRooms;
    }

    public int getSuiteRooms() {
        return suiteRooms;
    }
}