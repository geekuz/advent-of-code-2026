package dev.otabek.aoc2026;

import dev.otabek.aoc2026.day01.Day01;

import java.util.Map;

public final class PuzzleRegistry {

    private static final Map<Integer, Puzzle> PUZZLES = Map.of(
            1, new Day01()
    );

    private PuzzleRegistry() {
    }

    public static Puzzle forDay(int day) {
        Puzzle puzzle = PUZZLES.get(day);
        if (puzzle == null) {
            throw new IllegalArgumentException("Day " + day + " is not registered yet");
        }
        return puzzle;
    }
}
