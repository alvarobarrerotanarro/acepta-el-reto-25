package p121925;

import java.util.*;

public class E {
    public static Scanner in = new Scanner(System.in);

    List<Integer> attemptResults = new LinkedList<>();
    int speed = 0;

    public boolean attempt() {
        speed = 0;

        int n =  in.nextInt();  // Segments
        int a;                  // Acceleration
        int segCount = 0;       // Segment counter
        int max = 0;            // Best followed number of segments that keeps speed over 0.

        if (n < 1) {
            return false;
        }

        while (n-- > 0) {
            a = in.nextInt();
            if (speed + a > 0 || speed + a == 0 && speed > 0) {
                speed += a;
                segCount++;
            }
            else {
                if (max < segCount) {
                   max = segCount;
                }

                speed = 0;
                segCount = 0;
            }
        }

        attemptResults.add(Math.max(max, segCount));

        return true;
    }

    public static void main(String args[]) {
        E ej = new E();
        while (ej.attempt())
            ;
        for (Integer elto : ej.attemptResults) {
            System.out.println(elto);
        }
    }
}
