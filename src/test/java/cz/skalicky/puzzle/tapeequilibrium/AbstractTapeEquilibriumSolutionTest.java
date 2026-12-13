package cz.skalicky.puzzle.tapeequilibrium;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

/**
 * Use cases every {@link TapeEquilibriumSolution} must satisfy. Each implementation gets its own subclass.
 */
abstract class AbstractTapeEquilibriumSolutionTest {

    protected abstract TapeEquilibriumSolution createSolution();

    @Test
    void tapeWithSingleElement_SolutionCalculated_ReturnsMinusOne() {

        assertThat(createSolution().solution(new int[] { 1 })).isEqualTo(-1);
    }

    @Test
    void tapeWithTwoElements_SolutionCalculated_ReturnsDifferenceOfBoth() {

        assertThat(createSolution().solution(new int[] { 1, 2 })).isEqualTo(1);
    }

    @Test
    void tapeSplittableIntoEqualParts_SolutionCalculated_ReturnsZero() {

        assertThat(createSolution().solution(new int[] { 1, 2, 3 })).isZero();
    }

    @Test
    void tapeWithNegativeNumber_SolutionCalculated_ReturnsMinimalAbsoluteDifference() {

        assertThat(createSolution().solution(new int[] { 1, 0, -1 })).isEqualTo(2);
    }

    @Test
    void tapeWithoutEqualSplit_SolutionCalculated_ReturnsMinimalDifference() {

        assertThat(createSolution().solution(new int[] { 3, 1, 2, 4, 3 })).isEqualTo(1);
    }
}
