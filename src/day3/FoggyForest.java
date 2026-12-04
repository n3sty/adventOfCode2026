package day3;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

// # tree
// . ground
/* test map:
    #...#..
    .......
    ..#...#
    .......
    #...#..
    .......
    ..#...#
*/
// The goal is to detect squares. We're going to (for every # we encounter) count the distance to the next # in the row,
// add that distance to the row number and check if the bottom two corners exist as well.

public class FoggyForest {
    static ArrayList<char[]> map;
    static int mapSize = 0;

    public static ArrayList<char[]> readForest() {
        List<String> map = null;

        try {
            map = Files.readAllLines(Paths.get("src/day3/input.txt"));
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("Error reading the file: " + e.getMessage());
        }
        if (map == null) {
            return null;
        }

        ArrayList<char[]> forest = new ArrayList<char[]>();

        for (String line : map) {
            forest.add(line.toCharArray());
        }

        return forest;
    }

    public static boolean checkSquare(int y, int x, int dist) {
        if (x + dist >= mapSize || y + dist >= mapSize) return false;
        if (map.get(y + dist)[x] == '#' && map.get(y + dist)[x + dist] == '#') {
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {
        int squareCount = 0;
        map = readForest();
        mapSize = map.size();

        for (int row = 0; row < mapSize; row++) {
            for (int el = 0; el < mapSize; el++) {
                if (map.get(row)[el] == '#') {
                    for (int next = el + 1; next < mapSize; next++) {
                        if (!(map.get(row)[next] == '#')) continue;
                        else {
                            int dist = next - el;
                            boolean square = checkSquare(row, el, dist);
                            squareCount = checkSquare(row, el, dist) ? squareCount + 1 : squareCount;
                            if (square) System.out.println(String.format("square: (%s, %s), (%s, %s)", el, row, el + dist, row + dist));
                        }
                    }
                }
            }
        }

        System.out.println("squares found: " + squareCount);
    }

}
