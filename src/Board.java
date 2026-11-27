import java.util.Random;

public class Board {

    private static final String HIT = "\033[97;41m X \033[0m";
    private static final String MISS = "\033[97;43m * \033[0m";
    private static final String WATER = "\033[97;44m ~ \033[0m";


    private Ship[] fleet;
    private Cell[][] cells;
    private int attemps;

    public Board(int attemps) {
        this.cells = new Cell[10][10];
        this.fleet = new Ship[5];
        this.attemps = attemps;
        createFleet();
        placeFleet();
    }
    public boolean isShot(int x, int y) {
        if (cells[x][y]==null) {
            return false;
        }
        return cells[x][y].isShot();
    }

    public String shot(int x,int y) {
        Ship ship = null;
        String result = "¡AGUA!";

        attemps--;
        if (cells[x][y] != null)
            cells[x][y].setShot(true);
        else
            cells[x][y] = new Cell(true);

        ship = cells[x][y].getShip();

        if (ship != null) {
            ship.doDamage();
            result = "¡TOCADO!";
            if (ship.isDestroyed())
                result += "\n¡Y HUNDIDO!";

        }
        else {
            result = "!AGUA!";
        }
        return  result;


    }

    public String getFleet() {
        String result = "";
        for (Ship s:this.fleet) {
            result += s.toString() + "\n";
        }
        return result;
    }
    public boolean isLost() {
        return  attemps <= 0;
    }

    public boolean isWon() {
        boolean isWon = true;
        for (int i = 0; i < this.fleet.length; i++) {
            if (!fleet[i].isDestroyed()) {
                isWon = false;
            }
        }
        return isWon;
    }

    private void createFleet() {
        fleet[0] = new AircraftCarrier();
        fleet[1] = new Cruiser();
        fleet[2] = new Submarine();
        fleet[3] = new Battleship();
        fleet[4] = new Destroyer();
    }

    private boolean placeShip(Ship ship, int x, int y, boolean isHorizontal) {
        int size = ship.getSize();

        if (isHorizontal) {
            if (x + size > cells[0].length) {
                return false;
            }
            for (int i = x; i < x + size; i++) {
                if (cells[y][i] != null) {
                    return false;
                }
            }
            for (int i = x; i < x + size; i++) {
                cells[y][i] = new Cell(ship);
            }
        } else {
            if (y + size > cells.length) {
                return false;
            }

            for (int i = y; i < y + size; i++) {
                if (cells[i][x] != null) {
                    return false;
                }
            }
            for (int i = y; i < y + size; i++) {
                cells[i][x] = new Cell(ship);
            }
        }

        return true;
    }

    private void placeFleet() {

        Random random = new Random();
        for (int i=0; i < fleet.length; i++) {
            boolean placed = false;
            do {
                int x = random.nextInt(10);
                int y = random.nextInt(10);
                boolean direction = random.nextBoolean(); // True=Horizontal, False=Vertical
                placed = placeShip(fleet[i], x, y, direction);
            } while(!placed);
        }
    }



    @Override
    public String toString() {
        boolean reveal = this.isLost();
        StringBuilder sb = new StringBuilder("  ");

        // Cabecera de columnas (0 1 2 ... 9)
        for (int col = 0; col < cells[0].length; col++) {
            sb.append(" ").append(col).append(" ");
        }
        sb.append("\n");

        // Filas del tablero
        for (int row = 0; row < cells.length; row++) {
            sb.append(row).append(" "); // Índice de fila
            for (int col = 0; col < cells[row].length; col++) {
                Cell cell = cells[row][col];
                sb.append(cell == null ? WATER : cell.toString(reveal));
            }
            sb.append("\n");
        }

        return sb.toString();
    }
}
