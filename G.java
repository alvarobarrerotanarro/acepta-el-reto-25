package p121925;

import java.util.*;

public class G {
    public static Scanner in = new Scanner(System.in);

    List<Integer> attempts = new ArrayList<>();

    public boolean attempt() {
        int speed = 0, prevSpeed;
        int groups = 1;
        int trains;

        /*
         * La unica forma de finalizar los casos de prueba
         * es obervar cuando el usuario cierra la consola con CTRL+D.
         */
        try {
            trains = in.nextInt();
        } catch (NoSuchElementException e) {
            return false;
        }

        if (trains > 0) {
            speed = in.nextInt();
            for (int i = 0; i < trains - 1; i++) {
                prevSpeed = speed;
                speed = in.nextInt();

                if (prevSpeed <= speed) {
                    groups++;
                }
            }
            attempts.add(groups);
        } else {
            in.nextLine();
            attempts.add(0);
        }

        return true;
    }

    public static void main(String args[]) {
        G ej = new G();
        while (ej.attempt())
            ;
        for (Integer elto : ej.attempts) {
            System.out.println(elto);
        }
    }
}
