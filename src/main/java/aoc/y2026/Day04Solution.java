package aoc.y2026;

import com.google.common.collect.Lists;
import org.junit.jupiter.api.Test;
import utils.AdventOfCode;
import utils.Input;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static utils.Input.input;
import static utils.Input.mockInput;

@AdventOfCode(year = 2026, day = 4, name = "Perilous Pier")
public class Day04Solution {

    private static final String MOCK = """
            rgbrgbrgbr
            ?rv
            o??v???y
            ??bg?v??
            ??b?????
            ???
            """;

    private static final String MOCK2 = """
            rro??
            ?g
            ?g???
            ??r?????
            ??g?
            ??
            yy?v?o
            ???v
            b?g??
            ?y??v?or
            ????r?o
            ??
            ?????
            ?r??v?r
            """;

    @Test
    public void part1WithMockData() {
        assertEquals(16, solve(mockInput(MOCK)));
    }

    @Test
    public void part1() {
        assertEquals(7968, solve(input(this)));
    }

    @Test
    public void part2WithMockData() {
        assertEquals(16, solve2(mockInput(MOCK2)));
    }

    @Test
    public void part2() {
        assertEquals(1978, solve2(input(this)));
    }

    private int solve(Input input) {
        return input.lines().stream()
                .mapToInt(this::shortest)
                .sum();
    }

    private int solve2(Input input) {
        return shortest(input.text().replaceAll("\\n", ""));
    }

    private int shortest(String barcode) {
        var chars = barcode.chars()
                .mapToObj(c -> (char) c)
                .toList();

        for (int partitionSize = 1; partitionSize < chars.size() + 1; partitionSize++) {
            // split barcode into n strings of length i
            var partitions = Lists.partition(chars, partitionSize);

            if (allMatch(partitions)) {
                return partitionSize;
            }
        }

        return Integer.MAX_VALUE; // no match found
    }

    private boolean allMatch(List<List<Character>> partitions) {
        for (int i = 0; i < partitions.size(); i++) {
            for (int j = 0; j < partitions.size(); j++) {
                if (i != j && !match(partitions.get(i), partitions.get(j))) {
                    return false;
                }
            }
        }
        return true;
    }

    private boolean match(List<Character> chars1, List<Character> chars2) {
        for (int i = 0; i < chars1.size(); i++) {
            if (chars2.size() > i) {
                if (!(chars1.get(i) == '?' || chars2.get(i) == '?' || chars1.get(i) == chars2.get(i))) {
                    return false;
                }
            }
        }

        return true;
    }
}
