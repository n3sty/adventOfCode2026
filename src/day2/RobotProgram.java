package day2;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class RobotProgram {
    static int distance = 0;
    static char current = 'r';

    public static void setUp() {
        distance = 0;
        current = 'r';
    }

    static String getProgram() throws IOException {
        String program = null;
        program = Files.readString(Paths.get("src/day2/input.txt"));

        if (program == null) {
            throw new IOException("Unable to read program");
        }

        return program;
    }

    static String getRoad(char current) {
        String road = "roygbvroygbv";
        int i = road.indexOf(current); // automatically returns the first occurence
        return road.substring(i + 1);
    }

    static void executeProgram() throws IOException {
        executeProgram(getProgram());
    }

    static void executeProgram(String p) {
        for (char ch : p.toCharArray()) {
            String road = getRoad(current);
            distance += road.indexOf(ch) + 1; // program entry index
            current = ch;
        }
    }

    static void executeOptimalProgram() throws IOException {
        RearrangeProgram rp = new RearrangeProgram();

        rp.countOccurences(getProgram());
        executeProgram(rp.generateOptimalProgram());
    }

    public static void main(String[] args) throws IOException {
        setUp();

        executeProgram();
        System.out.println("distance: " + distance);

        setUp();

        executeOptimalProgram();
        System.out.println("furthest distance: " + distance);
    }
}
