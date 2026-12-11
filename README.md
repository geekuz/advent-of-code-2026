# Advent of Code 2026

My Java 21 solutions for [Advent of Code 2026](https://adventofcode.com/2026).

## Start solving

```bash
git clone https://github.com/geekuz/advent-of-code-2026.git
cd advent-of-code-2026
./mvnw test
```

For [Day 1: Dusty Shed](https://adventofcode.com/2026/day/1):

1. Download your personal puzzle input to `inputs/day01.txt`.
2. Implement `Day01.part1`.
3. Remove `@Disabled` from the Part 1 example test.
4. Run the test suite:

   ```bash
   ./mvnw test
   ```

5. Run your solution:

   ```bash
   ./mvnw -q exec:java -Dexec.args="1 1"
   ```

For Part 2, use `-Dexec.args="1 2"`.

## Layout

```text
src/main/java/dev/otabek/aoc2026/
├── Main.java                 # CLI runner
├── Puzzle.java               # common puzzle contract
├── PuzzleRegistry.java       # day-to-solution mapping
└── day01/Day01.java          # Day 1 solution

src/test/java/dev/otabek/aoc2026/
└── day01/Day01Test.java      # example-based tests

inputs/                       # personal inputs; *.txt is ignored
```

## Add another day

Create `day02/Day02.java` and its matching test, then register it in `PuzzleRegistry`.

## Notes

- Puzzle inputs are not committed, in accordance with their account-specific nature.
- Puzzle descriptions remain on the official Advent of Code website; this repository links to them rather than copying them.
- CI runs the Maven verification suite on every push and pull request.
