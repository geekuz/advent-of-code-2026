package dev.otabek.aoc2026.day01;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day01Test {

    private final Day01 puzzle = new Day01();

    @Test
    @Disabled("Enable while solving Part 1")
    void solvesPartOneExample() {
        List<String> input = List.of(
                "57", "57", "55", "57", "76", "78", "57",
                "45", "43", "78", "43", "76", "43", "78",
                "57", "45", "57", "76", "43", "43", "76"
        );

        assertEquals("186276", puzzle.part1(input));
    }

    @Test
    @Disabled("Part 2 unlocks after Part 1 is accepted")
    void solvesPartTwoExample() {
        assertEquals("TODO", puzzle.part2(List.of()));
    }
}
