package aoc.y2026;

import com.google.common.collect.Sets;
import utils.AdventOfCode;
import org.junit.jupiter.api.Test;
import utils.Input;

import java.util.Arrays;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static utils.Input.input;
import static utils.Input.mockInput;

@AdventOfCode(year = 2026, day = 5, name = "Rhythmic Factory")
public class Day05Solution {

    private static final String MOCK = """
            [9] [*9] [/2] [1->9] [oct] [bksp]
            """;

    @Test
    public void part1WithMockData() {
        assertEquals(4268, solve(mockInput(MOCK)));
    }

    @Test
    public void part1() {
        assertEquals(25445, solve(input(this)));
    }

    @Test
    public void part2WithMockData() {
        assertEquals(35332647, solve2(mockInput(MOCK)));
    }

    @Test
    public void part2() {
        assertEquals(38265882, solve2(input(this)));
    }

    private int solve(Input input) {
        var commands = Arrays.stream(input.text().strip().split("\\s"))
                .map(s -> s.replaceAll("[\\[\\]]", ""))
                .toList();

        var unique = Sets.<Integer>newHashSet();

        for (int i = 0; i < commands.size(); i++) {
            for (int j = 0; j < commands.size(); j++) {
                for (int k = 0; k < commands.size(); k++) {
                    var result = execute(commands.get(i), 0);
                    result = execute(commands.get(j), result);
                    result = execute(commands.get(k), result);
                    unique.add(result);
                }
            }
        }

        return unique.stream().mapToInt(i -> i).sum();
    }

    private int solve2(Input input) {
        var commands = Arrays.stream(input.text().strip().split("\\s"))
                .map(s -> s.replaceAll("[\\[\\]]", ""))
                .toList();

        var unique = Sets.<Integer>newHashSet();

        for (String command : commands) {
            execute(command, 0, unique, commands);
        }

        return unique.stream().mapToInt(i -> i).sum();
    }

    private void execute(String command, int value, Set<Integer> unique, List<String> commands) {
        var result = execute(command, value);

        if (result < 10000 && unique.add(result)) { // new unique value
            for (String next : commands) {
                execute(next, result, unique, commands);
            }
        }
    }


    private int execute(String command, int value) {
        return switch(command) {
            case String s when s.length() == 1 -> (value * 10) + Character.getNumericValue(s.charAt(0));
            case String s when s.startsWith("*") -> (value * Character.getNumericValue(s.charAt(1)));
            case String s when s.startsWith("/") -> (value / Character.getNumericValue(s.charAt(1)));
            case "oct" -> Integer.parseInt(Integer.toOctalString(value));
            case "bksp" -> value / 10;
            default -> Integer.parseInt(Integer.toString(value).replaceAll("" + command.charAt(0), "" + command.charAt(3)));
        };
    }
}
