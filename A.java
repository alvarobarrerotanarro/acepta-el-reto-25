package p121925;

import java.util.*;

class Vec2 {
    public int row;
    public int col;

    Vec2(int row, int col) {
        this.row = row;
        this.col = col;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (other == null || other.getClass() != getClass()) return false;

        Vec2 vec = (Vec2) other;
        return vec.row == row && vec.col == col;
    }

    @Override
    public int hashCode() {
        return String.format("%d-%d", row, col).hashCode();
    }

    @Override
    public String toString() {
        return String.format("Vec[row=%d, col=%d]", row, col);
    }
}

class Explorer {
    Set<Vec2> poses = new HashSet<>();
    public char map[][];
    public Vec2 pos = new Vec2(0, 0);
    public int steps;

    Explorer(char map[][]) {
        this.map = map;
    }

    public Explorer branch(Vec2 pos) {
        Explorer ex = new Explorer(map);
        ex.poses.addAll(poses);
        ex.pos = pos;
        ex.steps = steps + 1;
        return ex;
    }

    public void savePos() {
        poses.add(pos);
    }

    public boolean isValidPos() {
        if (poses.contains(pos)) return false;
        else if (0 > pos.row || pos.row >= map.length) return false;
        else if (0 > pos.col || pos.col >= map[pos.row].length) return false;
        return map[pos.row][pos.col] == '.';
    }

    public boolean isWinner() {
         return this.pos.row == map.length - 1 && this.pos.col == map[this.pos.row].length;
    }

    @Override
    public String toString() {
        return String.format("Explorer[pos=%s, steps=%d]", pos, steps);
    }
}

public class A {
    public static Scanner in = new Scanner(System.in);
    public static List<Integer> attempts = new LinkedList<>();

    private Explorer winner = null;
    private char map[][] = null;

    public Explorer init() {
        String line;
        int cols = in.nextInt();
        int rows = in.nextInt();
        in.nextLine();

        map = new char[rows][cols];
        for (int i = 0; i < rows; i++) {
            line = in.nextLine();
            for (int j = 0; j < cols; j++) {
                map[i][j] = line.charAt(j);
            }
        }

        return new Explorer(map);
    }

    public int getWinnerSteps() {
        return this.winner == null ? -1 : this.winner.steps;
    }

    public void explore(Explorer ex) {
        if (winner != null) {
            ;
        }
        else if (ex.isWinner()) {
            winner = ex;
        }
        else if (ex.isValidPos()) {
            Explorer next = null;
            List<Vec2> nextPoses = Arrays.asList(
                // Top & bottom
                new Vec2(ex.pos.row - 1, ex.pos.col),
                new Vec2(ex.pos.row + 1, ex.pos.col),
                // Left && right
                new Vec2(ex.pos.row, ex.pos.col - 1),
                new Vec2(ex.pos.row, ex.pos.col + 1),
                // Left corners
                new Vec2(ex.pos.row -1, ex.pos.col - 1),
                new Vec2(ex.pos.row + 1, ex.pos.col - 1),
                // Right corners
                new Vec2(ex.pos.row -1, ex.pos.col + 1),
                new Vec2(ex.pos.row + 1, ex.pos.col + 1)
            );

            ex.savePos();
            for (Vec2 eachPos : nextPoses)  {
                next = ex.branch(eachPos);
                explore(next);
            }
        }
    }

    public static boolean attempt() {
        A ej = new A();

        try {
            Explorer ex = ej.init();
            ej.explore(ex);
            attempts.add(ej.getWinnerSteps());
        } catch (NoSuchElementException e) {
            return false;
        }

        return true;
    }

    public static void main(String args[]) {
        while (attempt())
            ;
        for (Integer eachAttempt : attempts) {
            System.out.println(eachAttempt < 0 ? "IMPOSIBLE" : eachAttempt);
        }
    }
}
