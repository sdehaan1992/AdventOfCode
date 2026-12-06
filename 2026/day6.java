import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;

/**
 * @author Sander de Haan
 * @since 2026-12-06
 */
public class day6 {
    private static final List<Consumer<String[][]>> TRANSFORMATIONS = List.of(
        grid -> rotateMatrix(grid),
        grid -> rotateMatrix(grid),
        grid -> rotateMatrix(grid),
        grid -> {
            rotateMatrix(grid);
            flipMatrixUD(grid);
        },
        grid -> {
            flipMatrixUD(grid);
            flipMatrixLR(grid);
        },
        grid -> {
            flipMatrixLR(grid);
            transposeMatrix(grid);
        },
        grid -> {
            transposeMatrix(grid);
            transposeReverse(grid);
        }
    );

    public static void main(String[] args) throws IOException {
        long startp1 = System.nanoTime();
        long p1 = calculate();
        long endp1 = System.nanoTime();
        System.out.println("Part 1: " + p1 + " in " + (endp1 - startp1) / 1000000 + " ms");
        long startp2 = System.nanoTime();
        String p2 = calculate2();
        long endp2 = System.nanoTime();
        System.out.println("Part 2: " + p2 + " in " + (endp2 - startp2) / 1000000 + " ms");
    }

    private static long calculate() throws IOException {
        List<String> input = Files.readAllLines(Path.of("C:\\Users\\shaan\\Documents\\AdventOfCode\\2026\\input\\input"));
        Map<String, Set<String>> pointToNeighbourMap = new HashMap<>();
        for (String line : input) {
            String[] splitted = line.split("-");
            String[] connectedTo = splitted[1].split(",");
            if (!pointToNeighbourMap.containsKey(splitted[0])) {
                pointToNeighbourMap.put(splitted[0], new HashSet<>());
            }
            for (String connection : connectedTo) {
                if (!pointToNeighbourMap.containsKey(connection)) {
                    pointToNeighbourMap.put(connection, new HashSet<>());
                }
                pointToNeighbourMap.get(connection).add(splitted[0]);
                pointToNeighbourMap.get(splitted[0]).add(connection);
            }
        }

        List<Map.Entry<String, Set<String>>> corners =
            pointToNeighbourMap.entrySet().stream().filter(entry -> entry.getValue().size() == 2).toList();
        for (Map.Entry<String, Set<String>> corner : corners) {
            pointToNeighbourMap.remove(corner.getKey());
        }

        List<String> tempList = new ArrayList<>();
        List<Map.Entry<String, Set<String>>> edges =
            pointToNeighbourMap.entrySet().stream().filter(entry -> entry.getValue().size() == 3).toList();
        for (Map.Entry<String, Set<String>> edge : edges) {
            pointToNeighbourMap.remove(edge.getKey());
            tempList.add(edge.getKey());
        }
        while (!pointToNeighbourMap.isEmpty()) {
            edges =
                pointToNeighbourMap.entrySet().stream().filter(entry -> {
                    for (String value : entry.getValue()) {
                        if (tempList.contains(value)) {
                            return true;
                        }
                    }
                    return false;
                }).toList();
            tempList.clear();
            for (Map.Entry<String, Set<String>> edge : edges) {
                pointToNeighbourMap.remove(edge.getKey());
                tempList.add(edge.getKey());
            }
        }
        return Long.parseLong(tempList.get(0));
    }

    private static String calculate2() throws IOException {
        List<String> input = Files.readAllLines(Path.of("C:\\Users\\shaan\\Documents\\AdventOfCode\\2026\\input\\input"));
        Map<String, Set<String>> pointToNeighbourMap = new HashMap<>();
        for (String line : input) {
            String[] splitted = line.split("-");
            String[] connectedTo = splitted[1].split(",");
            if (!pointToNeighbourMap.containsKey(splitted[0])) {
                pointToNeighbourMap.put(splitted[0], new HashSet<>());
            }
            for (String connection : connectedTo) {
                if (!pointToNeighbourMap.containsKey(connection)) {
                    pointToNeighbourMap.put(connection, new HashSet<>());
                }
                pointToNeighbourMap.get(connection).add(splitted[0]);
                pointToNeighbourMap.get(splitted[0]).add(connection);
            }
        }

        int edgeLength = (int) Math.sqrt(pointToNeighbourMap.size());
        String[][] grid = new String[edgeLength][edgeLength];

        Map.Entry<String, Set<String>> corner =
            pointToNeighbourMap.entrySet().stream().filter(entry -> entry.getValue().size() == 2).findAny().get();
        pointToNeighbourMap.remove(corner.getKey());
        grid[0][0] = corner.getKey();
        for (int i = 1; i < edgeLength; i++) {
            for (Map.Entry<String, Set<String>> entry : pointToNeighbourMap.entrySet()) {
                if (entry.getValue().size() <= 3 && entry.getValue().contains(grid[0][i - 1])) {
                    pointToNeighbourMap.remove(entry.getKey());
                    grid[0][i] = entry.getKey();
                    break;
                }
            }
        }
        for (int row = 1; row < edgeLength; row++) {
            for (int column = 0; column < edgeLength; column++) {
                for (Map.Entry<String, Set<String>> entry : pointToNeighbourMap.entrySet()) {
                    if (entry.getValue().contains(grid[row - 1][column])) {
                        pointToNeighbourMap.remove(entry.getKey());
                        grid[row][column] = entry.getKey();
                        break;
                    }
                }
            }
        }

        Coordinate light1 = checkForCorrectness(edgeLength, grid);
        for (Consumer<String[][]> step : TRANSFORMATIONS) {
            if (light1 != null) {
                break;
            }
            step.accept(grid);
            light1 = checkForCorrectness(edgeLength, grid);
        }
        if (light1 == null) {
            return "wtf";
        }

        for (int y = 0; y < edgeLength; y++) {
            for (int x = 0; x < edgeLength; x++) {
                if (grid[y][x].equals("2026")) {
                    return (x + light1.x) + "," + (y + light1.y);
                }
            }
        }
        return "wtf";
    }

    private static Coordinate checkForCorrectness(int edgeLength, String[][] grid) {
        for (int y = 0; y < edgeLength; y++) {
            for (int x = 0; x < edgeLength; x++) {
                if (!grid[y][x].equals("1")) {
                    continue;
                }
                boolean inBounds = y + 29 < edgeLength && x - 18 >= 0 && x + 9 < edgeLength;
                if (inBounds && grid[y + 29][x - 18].equals("2") && grid[y + 5][x + 9].equals("3")) {
                    return new Coordinate(47 - x, 30 - y);
                }
                return null;
            }
        }
        return null;
    }

    static void rotateMatrix(String[][] mat) {
        int n = mat.length;
        String[][] res = new String[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                res[n - j - 1][i] = mat[i][j];
            }
        }

        for (int i = 0; i < n; i++) {
            System.arraycopy(res[i], 0, mat[i], 0, n);
        }
    }

    static void transposeMatrix(String[][] mat) {
        int n = mat.length;
        String[][] res = new String[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                res[i][j] = mat[j][i];
            }
        }

        for (int i = 0; i < n; i++) {
            System.arraycopy(res[i], 0, mat[i], 0, n);
        }
    }

    static void transposeReverse(String[][] mat) {
        flipMatrixUD(mat);
        transposeMatrix(mat);
        flipMatrixUD(mat);
    }

    static void flipMatrixUD(String[][] mat) {
        int n = mat.length;
        String[][] res = new String[n][n];

        for (int i = 0; i < n; i++) {
            System.arraycopy(mat[i], 0, res[n - 1 - i], 0, n);
        }

        for (int i = 0; i < n; i++) {
            System.arraycopy(res[i], 0, mat[i], 0, n);
        }
    }

    static void flipMatrixLR(String[][] mat) {
        int n = mat.length;
        String[][] res = new String[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                res[i][n - 1 - j] = mat[i][j];
            }
        }

        for (int i = 0; i < n; i++) {
            System.arraycopy(res[i], 0, mat[i], 0, n);
        }
    }

    private record Coordinate(int x, int y) {
    }
}
