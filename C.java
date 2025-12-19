package p121925;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class C {
    public static Scanner in = new Scanner(System.in);
    public static List<Integer> attempts = new ArrayList<>();

    private List<Integer> train = new LinkedList<>();
    private List<Integer> donkey = new LinkedList<>();

    public int countDonkeyWins() {
        int counter, perms;
        counter = perms = 0;

        for (int i = 0; i < train.size(); i++) {
            if (donkey.get(i) < train.get(i)) {
                counter++;
            }
        }

        for (int i = 0; i < counter; i++) {
            for (int j = i + 1; j < counter; j++) {
                perms++;
            }
        }

        return counter + perms;
    }

    public static boolean attempt() {
        C ej = new C();
        int stops = in.nextInt();

        if (stops <= 1) {
            return false;
        }

        for (int i = 0; i < stops - 1; i++) {
            ej.train.add(in.nextInt());
        }

        for (int i = 0; i < stops - 1; i++) {
            ej.donkey.add(in.nextInt());
        }

        attempts.add(ej.countDonkeyWins());

        return true;
    }

    public static void main(String args[]) {
        while (attempt())
            ;
        for (Integer elto : attempts) {
            System.out.println(elto);
        }
    }
}
