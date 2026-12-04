package main.java.aoc.day2;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class RearrangeProgram {
    private Map<Character, Integer> count = new HashMap<Character, Integer>();

    public void countOccurences(String program) {
        for (char ch : program.toCharArray()) {
            if (count.containsKey(ch)) {
                count.put(ch, count.get(ch) + 1);
            } else {
                count.put(ch, 1);
            }
        }
    }

    public String generateOptimalProgram() {
        String res = "";
        for (Entry<Character, Integer> ct : count.entrySet()) {
            for (int i = 0; i < ct.getValue(); i++) {
                res.concat(ct.getKey().toString());
            }
        }
        return res;
    }

    public Map<Character, Integer> getCount() {
        return count;
    }
}
