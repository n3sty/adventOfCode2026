package day5;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.LongUnaryOperator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RhythmicFactory {
    static long start = 0;
    static String input;
    static List<LongUnaryOperator> ops = new ArrayList<>();
    static Set<Long> result = new HashSet<Long>();
    static final int MAX = 9999;

    static void readInput() {
        try {
            input = Files.readString(Paths.get("src/day5/input.txt"));
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println(e.getMessage());
        }
    }

    static List<LongUnaryOperator> parse(String line) {
        List<LongUnaryOperator> ops = new ArrayList<>();
        Matcher m = Pattern.compile("\\[([^\\]]+)\\]").matcher(line);
        while (m.find())
            ops.add(toOp(m.group(1)));
        return ops;
    }

    static LongUnaryOperator toOp(String t) {
        if (t.equals("oct"))
            return x -> Operations.octal(x);
        if (t.equals("bksp"))
            return x -> Operations.backspace(x);
        if (t.startsWith("*")) {
            long n = Long.parseLong(t.substring(1));
            return x -> Operations.multiply(x, n);
        }
        if (t.startsWith("/")) {
            long n = Long.parseLong(t.substring(1));
            return x -> Operations.divide(x, n);
        }
        int arrow = t.indexOf("->");
        if (arrow >= 0) {
            String a = t.substring(0, arrow), b = t.substring(arrow + 2);
            return x -> Operations.replace(x, a, b);
        }
        return x -> Operations.append(x, t);
    }

    // Container for all possible operations.
    // Each one takes the current value and returns the new value;
    // none of them touch any shared state.
    static class Operations {
        static boolean limitDigits(long test) {
            String tmp = String.valueOf(test);
            return tmp.length() <= 4;
        }

        public static long append(long value, String in) {
            if (limitDigits(Long.parseLong(value + in))) {
                return Long.parseLong(value + in);
            } else {
                return value;
            }
        }

        public static long multiply(long value, long n) {
            if (limitDigits(value * n)) {
                return value * n;
            } else {
                return value;
            }
        }

        public static long divide(long value, long n) {
            if (limitDigits(value / n)) {
                return value / n;
            } else {
                return value;
            }
        }

        public static long replace(long value, String a, String b) {
            if (limitDigits(Long.parseLong(String.valueOf(value).replace(a, b)))) {
                return Long.parseLong(String.valueOf(value).replace(a, b));
            } else {
                return value;
            }
        }

        public static long octal(long value) {
            if (limitDigits(Long.parseLong(Long.toOctalString(value)))) {
                return Long.parseLong(Long.toOctalString(value));
            } else {
                return value;
            }

        }

        public static long backspace(long value) {
            String str = String.valueOf(value);
            if (str.length() <= 1) {
                return value;
            }
            return Long.parseLong(str.substring(0, str.length() - 1));
        }
    }

    static void execute() {
        for (var f : ops) {
            long one = f.applyAsLong(start);
            result.add(one);
            for (var g : ops) {
                long two = g.applyAsLong(start);
                result.add(two);
                for (var h : ops) {
                    long three = h.applyAsLong(start);
                    result.add(three);
                }
            }
        }
    }

    static void explore() {
        Deque<Long> todo = new ArrayDeque<>();
        todo.add(start);
        result.add(start);

        while (!todo.isEmpty()) {
            long value = todo.poll();
            for (var op : ops) {
                long next = op.applyAsLong(value);
                if (next > MAX)
                    continue;
                if (result.add(next)) {
                    todo.add(next);
                }
            }
        }
    }

    // Compute all possible outcomes with at most 3 chained operations
    public static void main(String[] args) {
        readInput();
        ops = parse(input);
        long sum = 0;

        execute();
        sum = result.stream().mapToLong(Long::longValue).sum();
        System.out.println(sum);

        sum = 0;
        result = new HashSet<>();

        explore();
        sum = result.stream().mapToLong(Long::longValue).sum();
        System.out.println(sum);
    }
}