package p121925;

import java.util.Scanner;

public class F {

    public static Scanner in = new Scanner(System.in);

    int attempts[];
    int attemptPos = 0;

    public void init() {
        int attemptsNum = in.nextInt();
        attempts = new int[attemptsNum];
    }

    public boolean attempt() {
        if (attempts == null || attempts.length < 1) {
            return false;
        }

        // General
        int tons = in.nextInt();
        int dis = in.nextInt();
        // Performance
        int performance = in.nextInt();
        // Expenses
        int coil = in.nextInt();
        int materialGoods = in.nextInt();
        int humanGoods = in.nextInt();

        int revenue = (tons * dis * performance) - (coil * dis * 2) - materialGoods - humanGoods;
        attempts[attemptPos++] = revenue;

        return attemptPos < attempts.length;
    }

    public static void main(String args[]) {
        F ej = new F();
        ej.init();
        while (ej.attempt())
            ;
        for (int elto : ej.attempts) {
            System.out.println(elto);
        }
    }
}
