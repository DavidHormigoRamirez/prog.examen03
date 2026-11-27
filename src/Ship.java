import exception.ShipSizeException;

public class Ship {
    private String name;
    private int size;
    private int damage;

    public Ship(String name,int size) {
        if (size <= 0) {
            throw new ShipSizeException();
        }
        this.name = name;

        this.size = size;
        this.damage = 0;
    }

    public boolean isDestroyed() {
        return size <= damage;
    }

    public int getSize(){
        return this.size;
    }



    public void doDamage() {
        this.damage++;
    }

    public String toChar() {
        return "\033[42;97m " + this.name.charAt(0) + " \033[0m";
    }
    @Override
    public String toString() {
        String state = "A Flote";
        if (isDestroyed()) {
            state = "Hundido";
        }
        return this.name + " [Impactos: " + this.damage + "/" + this.size + " - " + state + " ]";
    }

}
