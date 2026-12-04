import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * @author Sander de Haan
 * @since 2026-12-04
 */
public class day4 {
    public static void main(String[] args) throws IOException {
        long startp1 = System.currentTimeMillis();
        long p1 = calculate();
        long endp1 = System.currentTimeMillis();
        System.out.println("Part 1: " + p1 + " in " + (endp1 - startp1) + " ms");
        long startp2 = System.currentTimeMillis();
        long p2 = calculate2();
        long endp2 = System.currentTimeMillis();
        System.out.println("Part 2: " + p2 + " in " + (endp2 - startp2) + " ms");
    }

    private static long calculate() throws IOException {
        List<String> codes =
            Files.readAllLines(Path.of("C:\\Users\\shaan\\Documents\\AdventOfCode\\2026\\input\\input"));
        long instructions = 0L;
        for (String code : codes) {
            instructions += calculateMinimumInstructions(code);
        }
        return instructions;
    }

    private static long calculate2() throws IOException {
        String longBarcode = Files.readString(Path.of("C:\\Users\\shaan\\Documents\\AdventOfCode\\2026\\input\\input")).replace("\n", "");
        return calculateMinimumInstructions(longBarcode);
    }

    private static long calculateMinimumInstructions(String barcode) {
        for (int i = 1; i <= barcode.length(); i++) {
            char[] array = new char[i];
            char[] charArray = barcode.toCharArray();
            int j = 0;
            for (; j < charArray.length; j++) {
                char c = charArray[j];
                if (c != '?') {
                    int idx = j % i;
                    if (array[idx] == 0) {
                        array[idx] = c;
                    } else if (array[idx] != c) {
                        break;
                    }
                }
                if (j == charArray.length - 1) {
                    return i;
                }
            }
        }
        return -1L;
    }
}
