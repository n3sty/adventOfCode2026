package main.java.aoc.day1;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;

public class Day1 {
    public static void main(String[] args) throws IOException {
        List<String> content = Files.readAllLines(
                Paths.get("/home/jsi/dev/adventOfCode2026/src/main/java/aoc/day1/input.txt"), StandardCharsets.UTF_8);
        Integer[] input = new Integer[content.size()];
        for (int i = 0; i < content.size(); i++) {
            input[i] = Integer.valueOf(content.get(i));
        }

        HashMap<Integer, Integer> res = calculateMostAppearances(input);

        Map<Integer, Integer> sortedMap = res.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1, // Merge function
                        LinkedHashMap::new));

        int result = calculateTop3(sortedMap);

        System.out.println(result);
    }

    private static int calculateTop3(Map<Integer, Integer> input) {
        int product = 1;

        for (int i = 0; i < 3; i++) {
            Entry<Integer, Integer> min = Collections.min(input.entrySet(), (e1, e2) -> e1.getValue() - e2.getValue());
            product *= min.getKey();
            System.out.println("min: " + min.getKey() + ": " + min.getValue());
            input.remove(min.getKey());
        }

        return product;
    }

    private static HashMap<Integer, Integer> calculateMostAppearances(Integer[] input) {
        // Key: value
        // ID: # of appearances
        HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();

        for (int id : input) {
            if (map.containsKey(id)) {
                map.computeIfPresent(id, (_, v) -> v + 1);
            } else {
                map.put(id, 1);
            }
        }

        return map;
    }
}
