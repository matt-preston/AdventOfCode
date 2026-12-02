package aoc.y2026;

import com.google.common.collect.HashMultiset;
import com.google.common.collect.Iterables;
import com.google.common.collect.Multiset;
import com.google.common.collect.Multisets;
import utils.AdventOfCode;
import org.junit.jupiter.api.Test;
import utils.Input;

import static java.lang.Integer.compare;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static utils.Input.input;
import static utils.Input.mockInput;

@AdventOfCode(year = 2026, day = 1, name = "Dusty Shed")
public class Day01Solution {

    private static final String MOCK = """
            57
            57
            55
            57
            76
            78
            57
            45
            43
            78
            43
            76
            43
            78
            57
            45
            57
            76
            43
            43
            76
            """;

    @Test
    public void part1WithMockData() {
        assertEquals(186276, solve(mockInput(MOCK), false));
    }

    @Test
    public void part1() {
        assertEquals(122120325, solve(input(this), false));
    }

    @Test
    public void part2WithMockData() {
        assertEquals(193050, solve(mockInput(MOCK), true));
    }

    @Test
    public void part2() {
        assertEquals(134809948, solve(input(this), true));
    }

    private int solve(Input input, boolean reverse) {
        var set = HashMultiset.<String>create();
        set.addAll(input.lines());

        return Multisets.copyHighestCountFirst(set).entrySet().stream()
                .sorted((o1, o2) -> reverse ?   compare(o1.getCount(), o2.getCount()) : compare(o2.getCount(), o1.getCount()))
                .limit(3)
                .mapToInt(e -> Integer.parseInt(e.getElement()))
                .reduce(1, (left, right) -> left * right);
    }
}
