package cz.skalicky.puzzle.tapeequilibrium;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;
import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class TapeEquilibriumSolutionTest {

    private static final List<Supplier<TapeEquilibriumSolution>> SOLUTIONS = List.of(
            TomasTapeEquilibriumSolution::new,
            MarcoTapeEquilibriumSolution::new);

    private record TestCase(int[] tape, int expectedMinDifference) {
    }

    private static final List<TestCase> TEST_CASES = List.of(
            new TestCase(new int[] { 1 }, -1),
            new TestCase(new int[] { 1, 2 }, 1),
            new TestCase(new int[] { 1, 2, 3 }, 0),
            new TestCase(new int[] { 1, 0, -1 }, 2),
            new TestCase(new int[] { 3, 1, 2, 4, 3 }, 1));

    static Stream<Arguments> solutionsAndTestCases() {
        return SOLUTIONS.stream()
                .map(Supplier::get)
                .flatMap(solution -> TEST_CASES.stream()
                        .map(testCase -> Arguments.of(solution.getClass().getSimpleName(), solution,
                                // copy: some solutions modify the input array in place
                                testCase.tape().clone(), testCase.expectedMinDifference())));
    }

    @ParameterizedTest(name = "{0}: {2} -> {3}")
    @MethodSource("solutionsAndTestCases")
    void solution(final String solutionName, final TapeEquilibriumSolution solution, final int[] tape,
            final int expectedMinDifference) {

        final String tapeDescription = Arrays.toString(tape);
        assertThat(solution.solution(tape))
                .as("min difference of tape %s", tapeDescription)
                .isEqualTo(expectedMinDifference);
    }
}
