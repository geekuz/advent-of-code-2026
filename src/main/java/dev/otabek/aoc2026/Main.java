package dev.otabek.aoc2026;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public final class Main {

    private Main() {
    }

    public static void main(String[] args) throws IOException {
        if (args.length < 2 || args.length > 3) {
            printUsageAndExit();
        }

        int day = parsePositiveNumber(args[0], "day");
        int part = parsePositiveNumber(args[1], "part");
        if (part != 1 && part != 2) {
            throw new IllegalArgumentException("Part must be 1 or 2");
        }

        Path inputPath = args.length == 3
                ? Path.of(args[2])
                : Path.of("inputs", "day%02d.txt".formatted(day));
        List<String> input = Files.readAllLines(inputPath);
        Puzzle puzzle = PuzzleRegistry.forDay(day);
        String answer = part == 1 ? puzzle.part1(input) : puzzle.part2(input);

        System.out.println(answer);
    }

    private static int parsePositiveNumber(String raw, String label) {
        try {
            int value = Integer.parseInt(raw);
            if (value < 1) {
                throw new IllegalArgumentException(label + " must be positive");
            }
            return value;
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException(label + " must be a number", exception);
        }
    }

    private static void printUsageAndExit() {
        System.err.println("Usage: ./mvnw -q exec:java -Dexec.args=\"<day> <part> [input-file]\"");
        System.exit(2);
    }
}
