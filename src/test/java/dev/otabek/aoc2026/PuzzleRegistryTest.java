package dev.otabek.aoc2026;

import dev.otabek.aoc2026.day01.Day01;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PuzzleRegistryTest {

    @Test
    void registersDayOne() {
        assertInstanceOf(Day01.class, PuzzleRegistry.forDay(1));
    }

    @Test
    void rejectsUnregisteredDays() {
        assertThrows(IllegalArgumentException.class, () -> PuzzleRegistry.forDay(25));
    }
}
