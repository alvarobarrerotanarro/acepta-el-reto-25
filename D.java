package p121925;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class D {
    public static Scanner in = new Scanner(System.in);

    public final static int POUND = 12 * 20;
    public final static int SHILLING = 12;
    public final static int PENNY = 1;

    public final static int BASIC_INT = SHILLING;
    public final static int BASIC_EXT = (PENNY * 9);
    public final static int ADVAN_INT = SHILLING + (PENNY * 6);
    public final static int ADVAN_EXT = SHILLING;

    List<Integer> attempts = new ArrayList<>();
    int attemptNum = 0;

    public boolean attempt() {
        int acc = 0;
        int pounds, shillings, pennies;

        int basicInt = in.nextInt();
        int basicExt = in.nextInt();
        int advanInt = in.nextInt();
        int advanExt = in.nextInt();

        acc += basicInt * BASIC_INT;
        acc += basicExt * BASIC_EXT;
        acc += advanInt * ADVAN_INT;
        acc += advanExt * ADVAN_EXT;

        pounds = acc / POUND;
        shillings = acc % POUND / SHILLING;
        pennies = acc % POUND % SHILLING;

        attempts.add(pounds);
        attempts.add(shillings);
        attempts.add(pennies);

        return attempts.size() < attemptNum * 3;
    }

    public static void main(String args[]) {
        D ej = new D();
        ej.attemptNum = in.nextInt();

        while (ej.attemptNum > 0 && ej.attempt())
            ;

        for (int i = 0; i < ej.attempts.size(); i += 3) {
            System.out.printf(
                    "%d %d %d\n",
                    ej.attempts.get(i),
                    ej.attempts.get(i + 1),
                    ej.attempts.get(i + 2)
            );
        }
    }
}
