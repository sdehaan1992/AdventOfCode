import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

/**
 * @author Sander de Haan
 * @since 2026-12-02
 */
public class day2 {
    public static void main(String[] args) throws IOException {
        long startp1 = System.currentTimeMillis();
        long p1 = calculate();
        long endp1 = System.currentTimeMillis();
        long startp2 = System.currentTimeMillis();
        long p2 = calculate2();
        long endp2 = System.currentTimeMillis();
        System.out.println("Part 1: " + p1 + " in " + (endp1 - startp1) + " ms");
        System.out.println("Part 2: " + p2 + " in " + (endp2 - startp2) + " ms");
    }

    private static long calculate() throws IOException {
        String pattern = "roygbv";
        String program = Files.readAllLines(Path.of("C:\\Users\\shaan\\Documents\\AdventOfCode\\2026\\input\\input")).get(0);
        int position = 0;
        long distance = 0L;
        for (char next : program.toCharArray()) {
            int index = pattern.indexOf(next);
            if (index - position > 0) {
                distance += index - position;
            } else {
                distance += 6 + (index - position);
            }
            position = index;
        }

        return distance;
    }

    private static long calculate2() throws IOException {
        String pattern = "roygbv";
        Map<Character, Long> counts = new HashMap<>();
        counts.put('r', 0L);
        counts.put('o', 0L);
        counts.put('y', 0L);
        counts.put('g', 0L);
        counts.put('b', 0L);
        counts.put('v', 0L);
        String program = Files.readAllLines(Path.of("C:\\Users\\shaan\\Documents\\AdventOfCode\\2026\\input\\input")).get(0);
        for (char next : program.toCharArray()) {
            counts.merge(next, 1L, Long::sum);
        }

        int position = 0;
        long distance = counts.get('r') * 6;
        for (int i = pattern.length() - 1; i > 0; i--) {
            if (counts.get(pattern.charAt(i)) != 0) {
                if (i > position) {
                    distance += i - position;
                } else {
                    distance += 6 + (i - position);
                }
                distance += (counts.get(pattern.charAt(i)) - 1) * 6;
                position = i;
            }
        }

        return distance;
    }
}
