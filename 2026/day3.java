import com.sun.source.tree.Tree;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import static java.nio.file.Files.lines;

/**
 * @author Sander de Haan
 * @since 2026-12-03
 */
public class day3 {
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
        String input = Files.readString(Path.of("C:\\Users\\shaan\\Documents\\AdventOfCode\\2026\\input\\input"));
        int lineLength = input.indexOf('\n');
        input = input.replace("\n", "");
        int treeIdx = -1;
        long squares = 0;
        while (true) {
            treeIdx = input.indexOf('#', treeIdx + 1);
            if (treeIdx == -1) {
                break;
            }
            int y = Math.floorDiv(treeIdx, lineLength);
            int x = treeIdx % lineLength;
            for (int x1 = x + 1; x1 < lineLength; x1++) {
                char c = input.charAt(x1 + (y * lineLength));
                if (c == '#') {
                    int dx = x1 - x;
                    int idx1 = treeIdx + (dx * lineLength);
                    int idx2 = treeIdx + dx + (dx * lineLength);
                    if (idx1 < input.length() && idx2 < input.length() && input.charAt(idx1) == '#' && input.charAt(idx2) == '#') {
                        squares++;
                    }
                }
            }
        }
        return squares;
    }

    private static long calculate2() throws IOException {
        String input = Files.readString(Path.of("C:\\Users\\shaan\\Documents\\AdventOfCode\\2026\\input\\input"));
        int lineLength = input.indexOf('\n');
        input = input.replace("\n", "");
        int treeIdx = -1;
        long squares = 0;
        List<TreeCoordinate> trees = new ArrayList<>();
        while (true) {
            treeIdx = input.indexOf('#', treeIdx + 1);
            if (treeIdx == -1) {
                break;
            }
            trees.add(new TreeCoordinate(treeIdx % lineLength, Math.floorDiv(treeIdx, lineLength)));
        }
        for (int i = 0; i < trees.size() - 3; i++) {
            TreeCoordinate current = trees.get(i);
            for (int j = i + 1; j < trees.size(); j++) {
                TreeCoordinate next = trees.get(j);
                Vector currToNext = new Vector(next.x - current.x, next.y - current.y);
                Vector rotatedVector;

                if (currToNext.dx > 0) {
                    rotatedVector = currToNext.rotateClockwise();
                } else {
                    rotatedVector = currToNext.rotateCounterClockwise();
                }
                TreeCoordinate target1 = current.add(rotatedVector);
                TreeCoordinate target2 = current.add(currToNext.add(rotatedVector));
                int hits = 0;
                for (int k = j + 1; k < trees.size(); k++) {
                    TreeCoordinate tc = trees.get(k);
                    if (tc.equals(target1) || tc.equals(target2)) {
                        hits++;
                    }
                    if (hits == 2) {
                        squares++;
                        break;
                    }
                }
            }
        }

        return squares;
    }

    private record TreeCoordinate(int x, int y) {
        TreeCoordinate add(Vector vector) {
            return new TreeCoordinate(this.x + vector.dx, this.y + vector.dy);
        }
    }

    private record Vector(int dx, int dy) {
        Vector rotateClockwise() {
            return new Vector(-dy, dx);
        }

        Vector rotateCounterClockwise() {
            return new Vector(dy, -dx);
        }

        Vector add(Vector vector) {
            return new Vector(dx + vector.dx, dy + vector.dy);
        }
    }
}