package day4;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

/**
 * PerilousPier
 */
public class PerilousPier {
    static long count = 0;
    static List<String> barcodes;
    static String giantBarcode;

    static void readBarcodes() {
        Path path = Paths.get("src/day4/input.txt");
        try {
            barcodes = Files.readAllLines(path);
            giantBarcode = Files.readString(path).replace("\n", "");
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println(e.getMessage());
        }

    }

    // This is done using a weird "divide the characters in piles" algorithm
    // that I don't even fully grasp myself.
    static boolean fits(String code, int L) {
        char[] slot = new char[L]; // 0 = not yet decided
        for (int i = 0; i < code.length(); i++) {
            char c = code.charAt(i);
            if (c == '?')
                continue; // illegible matches anything
            int r = i % L;
            if (slot[r] == 0)
                slot[r] = c; // first known colour for this slot
            else if (slot[r] != c)
                return false;// conflict
        }
        return true;
    }

    static int minInstructions(String code) {
        for (int L = 1; L < code.length(); L++)
            if (fits(code, L))
                return L;
        return code.length();
    }

    public static void main(String[] args) {
        readBarcodes();
        for (String code : barcodes) {
            count += minInstructions(code);
        }
        System.out.println("total: " + count);
        
        System.out.println("giant barcode: " + minInstructions(giantBarcode));
    }
}