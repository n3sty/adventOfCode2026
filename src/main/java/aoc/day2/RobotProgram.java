package main.java.aoc.day2;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class RobotProgram {
    static String program;
    static int distance = 0;
    static char current = 'r';

    public static void setUp() {
        readProgram();
        distance = 0;
        current = 'r';
    }

    static void readProgram() {
        try {
            program = Files.readString(Paths.get("/home/jsi/dev/adventOfCode2026/src/main/java/aoc/day2/input.txt"))
                    .trim();
        } catch (Exception e) {
            System.out.println("Something went wrong reading the file");
        }
    }

    static String getRoad(char current) {
        String road = "roygbvroygbv";
        int i = road.indexOf(current); // automatically returns the first occurence
        return road.substring(i + 1);
    }

    static void executeProgram() {
        executeProgram(program);
    }

    static void executeProgram(String p) {
        for (char ch : p.toCharArray()) {
            String road = getRoad(current);
            distance += road.indexOf(ch) + 1; // program entry index
            current = ch;
        }
    }

    static void executeOptimalProgram() {
        RearrangeProgram rp = new RearrangeProgram();
        rp.countOccurences(program);

        System.out.println(rp.getCount());

        String optProgram = rp.generateOptimalProgram();

        System.out.println(optProgram);
    }

    public static void main(String[] args) {
        setUp();

        executeProgram();
        System.out.println("distance: " + distance);

        setUp();

        executeOptimalProgram();
        System.out.println("furthest distance: " + distance);
    }
}
