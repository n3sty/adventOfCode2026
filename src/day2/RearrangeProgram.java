package day2;

import java.util.HashMap;
import java.util.Map;

public class RearrangeProgram {
    private Map<Character, Integer> count = new HashMap<Character, Integer>();
    private final String ORDER = "rvbgyo";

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
        StringBuilder res = new StringBuilder();

        for (char c : ORDER.toCharArray()) {
            if (!count.containsKey(c)) {
                continue;
            }
            for (int i = 0; i < count.get(c); i++) {
                res.append(c);
            }
        }

        return res.toString();
    }

    public Map<Character, Integer> getCount() {
        return count;
    }
}
