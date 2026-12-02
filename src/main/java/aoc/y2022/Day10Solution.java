package aoc.y2022;

import com.google.common.collect.Lists;
import org.junit.jupiter.api.Test;
import utils.AdventOfCode;
import utils.Input;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static utils.Input.input;
import static utils.Input.mockInput;

@AdventOfCode(year = 2022, day = 10, name = "Cathode-Ray Tube")
public class Day10Solution {

    private static final String MOCK = """
            addx 15
            addx -11
            addx 6
            addx -3
            addx 5
            addx -1
            addx -8
            addx 13
            addx 4
            noop
            addx -1
            addx 5
            addx -1
            addx 5
            addx -1
            addx 5
            addx -1
            addx 5
            addx -1
            addx -35
            addx 1
            addx 24
            addx -19
            addx 1
            addx 16
            addx -11
            noop
            noop
            addx 21
            addx -15
            noop
            noop
            addx -3
            addx 9
            addx 1
            addx -3
            addx 8
            addx 1
            addx 5
            noop
            noop
            noop
            noop
            noop
            addx -36
            noop
            addx 1
            addx 7
            noop
            noop
            noop
            addx 2
            addx 6
            noop
            noop
            noop
            noop
            noop
            addx 1
            noop
            noop
            addx 7
            addx 1
            noop
            addx -13
            addx 13
            addx 7
            noop
            addx 1
            addx -33
            noop
            noop
            noop
            addx 2
            noop
            noop
            noop
            addx 8
            noop
            addx -1
            addx 2
            addx 1
            noop
            addx 17
            addx -9
            addx 1
            addx 1
            addx -3
            addx 11
            noop
            noop
            addx 1
            noop
            addx 1
            noop
            noop
            addx -13
            addx -19
            addx 1
            addx 3
            addx 26
            addx -30
            addx 12
            addx -1
            addx 3
            addx 1
            noop
            noop
            noop
            addx -9
            addx 18
            addx 1
            addx 2
            noop
            noop
            addx 9
            noop
            noop
            noop
            addx -1
            addx 2
            addx -37
            addx 1
            addx 3
            noop
            addx 15
            addx -21
            addx 22
            addx -6
            addx 1
            noop
            addx 2
            addx 1
            noop
            addx -10
            noop
            noop
            addx 20
            addx 1
            addx 2
            addx 2
            addx -6
            addx -11
            noop
            noop
            noop
            """;

    private static final String EXPECTED_MOCK = """
            ##..##..##..##..##..##..##..##..##..##..
            ###...###...###...###...###...###...###.
            ####....####....####....####....####....
            #####.....#####.....#####.....#####.....
            ######......######......######......####
            #######.......#######.......#######.....
            """;

    private static final String EXPECTED_PART2 = """
            ###..####.###...##....##.####.#....#..#.
            #..#....#.#..#.#..#....#.#....#....#.#..
            ###....#..#..#.#..#....#.###..#....##...
            #..#..#...###..####....#.#....#....#.#..
            #..#.#....#....#..#.#..#.#....#....#.#..
            ###..####.#....#..#..##..####.####.#..#.
            """;

    @Test
    public void part1WithMockData() {
        assertEquals(13140, solve(mockInput(MOCK)));
    }

    @Test
    public void part1() {
        assertEquals(11220, solve(input(this)));
    }

    @Test
    public void part2WithMockData() {
        assertEquals(EXPECTED_MOCK, render(mockInput(MOCK)));
    }

    @Test
    public void part2() {
        assertEquals(EXPECTED_PART2, render(input(this)));
    }

    private String render(Input input) {
        var instructions = Lists.newArrayList(input.lines());

        var buffer = "";

        for (int i = 0; i < 240; i++) {
            var column = i % 40;

            if(x == column || x == column + 1 || x == column - 1) {
                buffer += '#';
            } else {
                buffer += '.';
            }

            cycle(instructions);

            if (column == 39) {
                buffer += "\n";
            }
        }

        return buffer;
    }


    private int solve(Input input) {
        var instructions = Lists.newArrayList(input.lines());

        var result = 0;

        for (int i = 0; i < 220; i++) {
            if (i == 19 || i == 59 || i == 99 || i == 139 || i == 179 || i == 219) {
                result += x * (i + 1);
            }

            cycle(instructions);
        }

        return result;
    }

    private int x = 1;
    private int arg = 0;
    private boolean ready = true;

    private void cycle(List<String> instructions) {
        if (ready) {
            if (!instructions.isEmpty()) {
                var next = instructions.removeFirst();
                if (next.startsWith("addx")) {
                    arg = Integer.valueOf(next.split("\\s", 2)[1].trim());
                    ready = false;
                } else { // noop
                    ready = true;
                }
            }
        } else {
            x += arg;
            ready = true;
        }
    }
}
