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

    static boolean isTree(int y, int x) {
        return y >= 0 && y < mapSize && x >= 0 && x < mapSize && map.get(y)[x] == '#';
    }

    public static void main(String[] args) {
        long squareCount = 0;
        map = readForest();
        mapSize = map.size();

        for (int y = 0; y < mapSize; y++) {
            for (int x = 0; x < mapSize; x++) {
                if (!isTree(y, x))
                    continue;

                // edge vector (dx, dy) from A=(x, y) to B(x + dx, y + dy)
                for (int dx = 1; x + dx < mapSize; dx++) {
                    for (int dy = 0; y + dy < mapSize; dy++) {
                        if (!isTree(y + dy, x + dx))
                            continue;
                        if (isTree(y + dx, x - dy) && isTree(y + dy + dx, x + dx - dy)) {
                            squareCount++;
                        } 
                    }
                }
            }
        }

        System.out.println("squares found: " + squareCount);
    }

}
