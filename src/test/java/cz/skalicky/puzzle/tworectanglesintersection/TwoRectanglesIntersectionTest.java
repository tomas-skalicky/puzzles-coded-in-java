package cz.skalicky.puzzle.tworectanglesintersection;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class TwoRectanglesIntersectionTest {

    @Test
    void overlappingRectangles_IntersectionCalculated_ReturnsAreaOfOverlap() {

        assertThat(TwoRectanglesIntersection.solve(0, 2, 5, 10, 3, 1, 20, 15)).isEqualTo(16);
    }

    @Test
    void rectanglesTouchingAlongEdge_IntersectionCalculated_ReturnsZero() {

        assertThat(TwoRectanglesIntersection.solve(0, 2, 5, 10, 5, 1, 20, 15)).isZero();
    }

    @Test
    void rectanglesTouchingAtCorner_IntersectionCalculated_ReturnsZero() {

        assertThat(TwoRectanglesIntersection.solve(0, 2, 5, 10, 5, 10, 20, 15)).isZero();
    }

    @Test
    void overlapAreaExceedingIntRange_IntersectionCalculated_ReturnsMinusOne() {

        assertThat(TwoRectanglesIntersection.solve(0, 2, 5, Integer.MAX_VALUE / 2, 2, 10, 20, Integer.MAX_VALUE))
                .isEqualTo(-1);
    }
}
