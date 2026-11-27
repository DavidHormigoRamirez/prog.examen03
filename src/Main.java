import java.util.Random;
import java.util.Scanner;

public class Main {



    public static void main(String[] args) {
        Random random = new Random();
        Scanner scan = new Scanner(System.in);
        Board board = new Board(30);

        for (int i = 0; i < 30; i++) {
            boolean coordenadasIncorrectas = true;
            System.out.println("Ataque " + i);
            do {
                System.out.print("X: ");
                int x = scan.nextInt();
                //int x = random.nextInt(10);
                System.out.print("Y: ");
                int y = scan.nextInt();
                //int y = random.nextInt(10);

                if (!board.isShot(x, y)) {
                    System.out.println(board.shot(x, y));
                    coordenadasIncorrectas = false;
                } else {
                    System.out.println("Ya se disparo, vuelva");
                }
            } while (coordenadasIncorrectas);
            if (!board.isLost())
                System.out.println(board);

        }

        System.out.println("ESTADO FLOTA");
        System.out.println("==========================");
        System.out.println(board.getFleet());
        System.out.println(board);

    }
}
