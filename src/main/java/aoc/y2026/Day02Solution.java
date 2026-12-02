package aoc.y2026;

import utils.AdventOfCode;
import org.junit.jupiter.api.Test;
import utils.Input;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static utils.Input.input;
import static utils.Input.mockInput;

@AdventOfCode(year = 2026, day = 2, name = "Fulminating Farmland")
public class Day02Solution {

    private static final String MOCK1 = "obbvb";
    private static final String MOCK2 = "roygbv";
    private static final String MOCK3 = "vbgyor";
    private static final String MOCK4 = "vvvvvv";

    private static final String MOCK5 = "rybryb";
    private static final String MOCK6 = "vrvbvg";
    private static final String MOCK7 = "groovyyoyo";
    private static final String MOCK8 = "roygbvroygbvroygbv";

    @Test
    public void part1WithMockData() {
        assertEquals(16, solvePt1(mockInput(MOCK1)));
        assertEquals(11, solvePt1(mockInput(MOCK2)));
        assertEquals(30, solvePt1(mockInput(MOCK3)));
        assertEquals(35, solvePt1(mockInput(MOCK4)));
    }

    @Test
    public void part1() {
        assertEquals(3672, solvePt1(input(this)));
    }

    @Test
    public void part2WithMockData() {
        assertEquals(32, solvePt2(mockInput(MOCK5)));
        assertEquals(33, solvePt2(mockInput(MOCK6)));
        assertEquals(55, solvePt2(mockInput(MOCK7)));
        assertEquals(103, solvePt2(mockInput(MOCK8)));
    }

    @Test
    public void part2() {
        assertEquals(5959, solvePt2(input(this)));
    }

    private int solvePt1(Input input) {
        var program = input.text().trim();
        var position = 0;
        var travelled = 0;

        var pattern = "roygbv".repeat(program.length());

        for (char c : program.toCharArray()) {
            var next = pattern.indexOf(c, position + 1);
            travelled += next - position;
            position = next;
        }

        return travelled;
    }

    private int solvePt2(Input input) {
        var position = 0;
        var travelled = 0;

        var program = input.text().trim().chars().
                mapToObj(c -> (char)c)
                .collect(Collectors.toCollection(ArrayList::new));

        var pattern = "roygbv".repeat(program.size());

        while(!program.isEmpty()) {
            var unique = Set.copyOf(program);

            var maxInstruction = 'r';
            var maxNext = 0;
            var maxDistance = 0;

            for (Character c : unique) {
                var next = pattern.indexOf(c, position + 1);
                var distance = next - position;
                if (distance > maxDistance) {
                    maxInstruction = c;
                    maxNext = next;
                    maxDistance = distance;
                }
            }

            program.remove((Character)maxInstruction);
            travelled += maxDistance;
            position = maxNext;
        }

        return travelled;
    }
}
