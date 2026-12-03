package aoc.y2026;

import utils.AdventOfCode;
import org.junit.jupiter.api.Test;
import utils.Input;
import utils.Utils;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static utils.Input.input;
import static utils.Input.mockInput;

@AdventOfCode(year = 2026, day = 3, name = "Foggy Forest")
public class Day03Solution {

    private static final String MOCK1 = """
            #...#
            .....
            .....
            .....
            #...#
            """;

    private static final String MOCK2 = """
            .#..#
            .....
            .....
            .#..#
            .....
            """;

    private static final String MOCK3 = """
            .....
            .....
            .##..
            .##..
            .....
            """;

    private static final String MOCK4 = """
            #.###
            .##.#
            ##.##
            .#.#.
            .##.#
            """;

    private static final String MOCK5 = """
            #.###
            .##.#
            ##.##
            .#.#.
            .##.#
            """;

    private static final String MOCK6 = """
            #..#
            .##.
            .##.
            #..#
            """;

    private static final String MOCK7 = """
            #...#
            .....
            ..#.#
            .....
            #.#.#
            """;

    private static final String MOCK8 = """
            #...#..
            .......
            ..#...#
            .......
            #...#..
            .......
            ..#...#
            """;

    private static final String MOCK9 = """
            #...#..
            .......
            ..#...#
            .......
            #...#..
            .......
            ..#...#
            """;

    private static final String MOCK10 = """
            #.#.#
            .....
            #.#.#
            .....
            #.#.#
            """;

    private static final String MOCK11 = """
            #####
            #####
            #####
            #####
            #####
            """;


    private static final String MOCK2_1 = """
            #...#
            .....
            .....
            .....
            #...#
            """;

    private static final String MOCK2_2 = """
            .#...
            ....#
            .....
            #....
            ...#.
            """;

    private static final String MOCK2_3 = """
            ..#..
            .....
            #...#
            .....
            ..#..
            """;

    private static final String MOCK2_4 = """
            ....#..
            .......
            #......
            .......
            ......#
            .......
            ..#....
            """;

    private static final String MOCK2_5 = """
            #..#..#
            .......
            .......
            #..#..#
            .......
            .......
            #..#..#
            """;

    private static final String MOCK2_6 = """
            ..#....
            ....#..
            .#....#
            ...#...
            #....#.
            ..#....
            ....#..
            """;

    private static final String MOCK2_7 = """
            #.###
            .##.#
            ##.##
            .#.#.
            .##.#
            """;

    private static final String MOCK2_8 = """
            #######
            #######
            #######
            #######
            #######
            #######
            #######
            """;

    @Test
    public void part1WithMockData() {
        assertEquals(1, solve(mockInput(MOCK1), true));
        assertEquals(1, solve(mockInput(MOCK2), true));
        assertEquals(1, solve(mockInput(MOCK3), true));
        assertEquals(1, solve(mockInput(MOCK4), true));
        assertEquals(1, solve(mockInput(MOCK5), true));
        assertEquals(2, solve(mockInput(MOCK6), true));
        assertEquals(2, solve(mockInput(MOCK7), true));
        assertEquals(2, solve(mockInput(MOCK8), true));
        assertEquals(2, solve(mockInput(MOCK9), true));
        assertEquals(5, solve(mockInput(MOCK10), true));
        assertEquals(30, solve(mockInput(MOCK11), true));
    }

    @Test
    public void part1() {
        assertEquals(270, solve(input(this), true));
    }

    @Test
    public void part2WithMockData() {
        assertEquals(1, solve(mockInput(MOCK2_1), false));
        assertEquals(1, solve(mockInput(MOCK2_2), false));
        assertEquals(1, solve(mockInput(MOCK2_3), false));
        assertEquals(1, solve(mockInput(MOCK2_4), false));
        assertEquals(6, solve(mockInput(MOCK2_5), false));
        assertEquals(6, solve(mockInput(MOCK2_6), false));
        assertEquals(5, solve(mockInput(MOCK2_7), false));
        assertEquals(196, solve(mockInput(MOCK2_8), false));
    }

    @Test
    public void part2() {
        assertEquals(821, solve(input(this), false));
    }

    private int solve(Input input, boolean part1) {
        var matrix = Utils.matrix(input);

        var count = 0;

        for (int r1 = 0; r1 < matrix.length; r1++) {
            for (int c1 = 0; c1 < matrix[r1].length; c1++) {
                if (matrix[r1][c1] == '#') {
                    for (int r2 = r1; r2 < matrix.length; r2++) {
                        for (int c2 = c1+1; c2 < matrix[r2].length; c2++) {
                            if (matrix[r2][c2] == '#') {
                                var rdiff = r2 - r1;
                                var cdiff = c2 - c1;
                                if (tree(matrix, r2 + cdiff, c2 - rdiff) &&
                                    tree(matrix, r1 + cdiff, c1 - rdiff)) {
                                    count++;
                                }
                            }
                        }

                        if(part1) {
                            break; // only allow grid aligned squares
                        }
                    }
                }
            }
        }

        return count;
    }

    private boolean tree(char[][] matrix, int row, int column) {
        if (row > -1 && column > -1 && row < matrix.length && column < matrix[0].length) {
            return matrix[row][column] == '#';
        }
        return false;
    }
}
