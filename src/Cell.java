public class Cell {
    private static final String HIT = "\033[97;41m X \033[0m";
    private static final String MISS = "\033[97;43m * \033[0m";
    private static final String WATER = "\033[97;44m ~ \033[0m";

    private Ship ship;
    private boolean shot;
    public Cell(Ship ship) {
        this.ship = ship;
        this.shot = false;
    }
    public Cell(boolean shot) {
        this.ship = null;
        this.shot = shot;
    }

    public Ship getShip() {
        return this.ship;
    }
    public boolean isShot() {
        return this.shot;
    }

    public void setShot(boolean shot) {
        this.shot = shot;
    }

    @Override
    public String toString() {
        return toString(false);

    }

    public String toString(boolean reveal) {

        if (ship == null) {
            return MISS;  // 'O'
        }
        if (ship.isDestroyed() || reveal) {
            return ship.toChar(); // 'P', 'A', 'C', 'S', 'D'
        }
        if (!shot) {
            return WATER; // '~'
        }
        return HIT;
    }
}
