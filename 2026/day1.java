import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

/**
 * @author Sander de Haan
 * @since 2026-12-01
 */
public class day1 {
    public static void main(String[] args) throws IOException {
        long startp1 = System.currentTimeMillis();
        long p1 = calculate(false);
        long endp1 = System.currentTimeMillis();
        long startp2 = System.currentTimeMillis();
        long p2 = calculate(true);
        long endp2 = System.currentTimeMillis();
        System.out.println("Part 1: " + p1 + " in " + (endp1 - startp1) + " ms");
        System.out.println("Part 2: " + p2 + " in " + (endp2 - startp2) + " ms");
    }

    private static long calculate(final boolean isInverse) throws IOException {
        Map<Long, Long> counts = new HashMap<>();
        Files.readAllLines(Path.of("C:\\Users\\shaan\\Documents\\AoC\\example.txt"))
             .forEach(line -> counts.merge(Long.parseLong(line), 1L, Long::sum));
        return counts.entrySet()
                     .stream()
                     .sorted((a, b) -> Long.compare(a.getValue(), b.getValue()) * (isInverse ? 1 : -1))
                     .limit(3).map(Map.Entry::getKey).reduce(1L, (a, b) -> a * b);

    }
}
