import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

/**
 * @author Sander de Haan
 * @since 2026-12-05
 */
public class day5 {

    private static final Function<String, String>[] FUNCTIONS = createFunctions();

    public static void main(String[] args) {
        long startp1 = System.nanoTime();
        long p1 = calculate(true);
        long endp1 = System.nanoTime();
        System.out.println("Part 1: " + p1 + " in " + (endp1 - startp1) / 1000000 + " ms");
        long startp2 = System.nanoTime();
        long p2 = calculate(false);
        long endp2 = System.nanoTime();
        System.out.println("Part 2: " + p2 + " in " + (endp2 - startp2) / 1000000 + " ms");
    }

    private static long calculate(boolean isPart1) {
        Map<String, Integer> numberToPresses = new ConcurrentHashMap<>();
        numberToPresses.put("0", 0);
        int presses = 0;
        long beforeSize = 0L;
        long afterSize = 0L;
        do {
            beforeSize = numberToPresses.size();
            for (Map.Entry<String, Integer> entry : numberToPresses.entrySet()) {
                if (entry.getValue() == presses) {
                    for (Function<String, String> function : FUNCTIONS) {
                        String newVal = function.apply(entry.getKey());
                        if (!numberToPresses.containsKey(newVal) && Integer.parseInt(newVal) < 10000) {
                            numberToPresses.put(newVal, presses + 1);
                        }
                    }
                }
            }
            afterSize = numberToPresses.size();
            presses++;
            if (isPart1 && presses == 3) {
                break;
            }
        } while (beforeSize != afterSize);
        return numberToPresses.keySet().stream().mapToLong(Long::parseLong).sum();
    }

    private static Function<String, String>[] createFunctions() {
        Function<String, String>[] functions = new Function[10];
        functions[0] = s -> s;
        functions[1] = s -> String.valueOf(Integer.parseInt(s) * 9);
        functions[2] = s -> String.valueOf(Integer.parseInt(s) / 2);
        functions[3] = s -> s.replace("1", "9");
        functions[4] = s -> s.replace("0", "9");
        functions[5] = s -> Integer.toOctalString(Integer.parseInt(s));
        functions[6] = s -> {
            if (s.length() == 1) {
                return "0";
            } else {
                return s.substring(0, s.length() - 1);
            }
        };
        functions[7] = s -> String.valueOf(Integer.parseInt(s.concat("3")));
        functions[8] = s -> String.valueOf(Integer.parseInt(s.concat("7")));
        functions[9] = s -> String.valueOf(Integer.parseInt(s) * 8);
        return functions;
    }
}
