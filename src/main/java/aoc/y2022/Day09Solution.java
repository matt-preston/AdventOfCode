package aoc.y2022;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import org.junit.jupiter.api.Test;
import utils.AdventOfCode;
import utils.Direction;
import utils.Input;
import utils.Vector2;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static utils.Input.input;
import static utils.Input.mockInput;

@AdventOfCode(year = 2022, day = 9, name = "Rope Bridge")
public class Day09Solution {

    private static final String MOCK = """
            R 4
            U 4
            L 3
            D 1
            R 4
            D 1
            L 5
            R 2
            """;

    private static final String MOCK2 = """
            R 5
            U 8
            L 8
            D 3
            R 17
            D 10
            L 25
            U 20
            """;

    private static final Map<String, Direction> DIR = Map.of(
            "R", Direction.EAST,
            "L", Direction.WEST,
            "U", Direction.NORTH,
            "D", Direction.SOUTH
    );

    @Test
    public void part1WithMockData() {
        assertEquals(13, solve(mockInput(MOCK), 2));
    }

    @Test
    public void part1() {
        assertEquals(6376, solve(input(this), 2));
    }

    @Test
    public void part2WithMockData() {
        assertEquals(36, solve(mockInput(MOCK2), 10));
    }

    @Test
    public void part2() {
        assertEquals(2607, solve(input(this), 10));
    }

    private int solve(Input input, int knotCount) {

        // 0 is head, knotCount-1 is tail
        var knots = Lists.<Vector2>newArrayList();
        for (int k = 0; k < knotCount; k++) {
            knots.add(new Vector2(0, 0));
        }

        var set = Sets.<Vector2>newHashSet();
        set.add(knots.getLast());

        for (String command : input.lines()) {

            var parts = command.split("\\s");
            var direction = DIR.get(parts[0]);
            var distance = Integer.parseInt(parts[1]);

            for (int i = 0; i < distance; i++) {
                // move the head
                knots.set(0, knots.get(0).move(direction));

                for (int t = 1; t < knots.size(); t++) {
                    var head = knots.get(t - 1);
                    var tail = knots.get(t);

                    // chase tail to catch up with the head
                    if (Math.abs(head.x() - tail.x()) < 2 && Math.abs(head.y() - tail.y()) < 2) {
                        // do nothing, already adjacent or on top of each other
                    } else {
                        int xOffset = 0;
                        if (head.x() > tail.x()) {
                            xOffset = 1;
                        } else if (head.x() < tail.x()) {
                            xOffset = -1;
                        }

                        int yOffset = 0;
                        if (head.y() > tail.y()) {
                            yOffset = 1;
                        } else if (head.y() < tail.y()) {
                            yOffset = -1;
                        }

                        tail = tail.add(xOffset, yOffset);
                    }

                    knots.set(t, tail);
                }

                set.add(knots.getLast());
            }
        }

        return set.size();
    }
}
