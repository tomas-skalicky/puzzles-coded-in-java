package cz.skalicky.puzzle.tapeequilibrium;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

/**
 * Use cases every {@link TapeEquilibriumSolution} must satisfy. Each implementation gets its own subclass.
 * <p>
 * In the pictures, {@code |} marks where the tape is split into a left and a right part.
 */
abstract class AbstractTapeEquilibriumSolutionTest {

    protected abstract TapeEquilibriumSolution createSolution();

    /**
     * <pre>
     *  tape:  [ 1 ]
     *
     *  no position to split at, so the result is -1
     * </pre>
     */
    @Test
    void tapeWithSingleElement_SolutionCalculated_ReturnsMinusOne() {

        assertThat(createSolution().solution(new int[] { 1 })).isEqualTo(-1);
    }

    /**
     * <pre>
     *  tape:  [ 1   2 ]
     *  P=1:     1 | 2     |1 - 2| = 1   (minimum)
     * </pre>
     */
    @Test
    void tapeWithTwoElements_SolutionCalculated_ReturnsDifferenceOfBoth() {

        assertThat(createSolution().solution(new int[] { 1, 2 })).isEqualTo(1);
    }

    /**
     * <pre>
     *  tape:  [ 1   2   3 ]
     *  P=1:     1 | 2   3     |1 - 5| = 4
     *  P=2:     1   2 | 3     |3 - 3| = 0   (minimum)
     * </pre>
     */
    @Test
    void tapeSplittableIntoEqualParts_SolutionCalculated_ReturnsZero() {

        assertThat(createSolution().solution(new int[] { 1, 2, 3 })).isZero();
    }

    /**
     * <pre>
     *  tape:  [ 1   0  -1 ]
     *  P=1:     1 | 0  -1     |1 - (-1)| = 2   (minimum)
     *  P=2:     1   0 |-1     |1 - (-1)| = 2   (minimum)
     * </pre>
     */
    @Test
    void tapeWithNegativeNumber_SolutionCalculated_ReturnsMinimalAbsoluteDifference() {

        assertThat(createSolution().solution(new int[] { 1, 0, -1 })).isEqualTo(2);
    }

    /**
     * <pre>
     *  tape:  [ 3   1   2   4   3 ]
     *  P=1:     3 | 1   2   4   3     | 3 - 10| = 7
     *  P=2:     3   1 | 2   4   3     | 4 -  9| = 5
     *  P=3:     3   1   2 | 4   3     | 6 -  7| = 1   (minimum)
     *  P=4:     3   1   2   4 | 3     |10 -  3| = 7
     * </pre>
     */
    @Test
    void tapeWithoutEqualSplit_SolutionCalculated_ReturnsMinimalDifference() {

        assertThat(createSolution().solution(new int[] { 3, 1, 2, 4, 3 })).isEqualTo(1);
    }

    /**
     * <pre>
     *  before:  [ 3   1   2   4   3 ]
     *  after:   [ 3   1   2   4   3 ]   the caller's array is not modified
     * </pre>
     */
    @Test
    void anyTape_SolutionCalculated_LeavesTapeUnchanged() {

        final int[] tape = { 3, 1, 2, 4, 3 };

        createSolution().solution(tape);

        assertThat(tape).containsExactly(3, 1, 2, 4, 3);
    }
}
