/**
 * Inventory Service
 * Maintains room availability and updates inventory safely.
 *
 * @version 6.0
 */

class Inventory {

    private int single;
    private int doubleRoom;
    private int suite;

    // Constructor
    public Inventory(int single, int doubleRoom, int suite) {
        this.single = single;
        this.doubleRoom = doubleRoom;
        this.suite = suite;
    }

    // Getters (read availability)

    public int getSingle() {
        return single;
    }

    public int getDoubleRoom() {
        return doubleRoom;
    }

    public int getSuite() {
        return suite;
    }

    // Decrement methods (update inventory)

    public void decrementSingle() {
        if (single > 0) {
            single--;
        }
    }

    public void decrementDouble() {
        if (doubleRoom > 0) {
            doubleRoom--;
        }
    }

    public void decrementSuite() {
        if (suite > 0) {
            suite--;
        }
    }
}