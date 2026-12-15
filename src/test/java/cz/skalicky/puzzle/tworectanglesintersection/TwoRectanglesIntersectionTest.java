package cz.skalicky.puzzle.tworectanglesintersection;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

/**
 * Pictures are not to scale. {@code #} marks the intersection.
 */
class TwoRectanglesIntersectionTest {

    /**
     * <pre>
     *                  +------------------+ (20,15)
     *                  |        B         |
     *    +-------------+-------+ (5,10)   |
     *    |        A    |#######|          |
     *    |             |#######|          |
     *    +-------------+-------+          |
     *  (0,2)           |                  |
     *                  +------------------+
     *                (3,1)
     *
     *  area = (5 - 3) x (10 - 2) = 2 x 8 = 16
     * </pre>
     */
    @Test
    void overlappingRectangles_IntersectionCalculated_ReturnsAreaOfOverlap() {

        assertThat(TwoRectanglesIntersection.solve(0, 2, 5, 10, 3, 1, 20, 15)).isEqualTo(16);
    }

    /**
     * <pre>
     *                  +------------------+ (20,15)
     *                  |                  |
     *    +-------------+ (5,10)           |
     *    |        A    |        B         |
     *    |             |                  |
     *    +-------------+                  |
     *  (0,2)           |                  |
     *                  +------------------+
     *                (5,1)
     *
     *  the rectangles share only the edge x = 5, so area = 0
     * </pre>
     */
    @Test
    void rectanglesTouchingAlongEdge_IntersectionCalculated_ReturnsZero() {

        assertThat(TwoRectanglesIntersection.solve(0, 2, 5, 10, 5, 1, 20, 15)).isZero();
    }

    /**
     * <pre>
     *                  +------------------+ (20,15)
     *                  |        B         |
     *                  |                  |
     *    +-------------+------------------+
     *    |        A    | (5,10)
     *    |             |
     *    +-------------+
     *  (0,2)
     *
     *  the rectangles share only the corner (5,10), so area = 0
     * </pre>
     */
    @Test
    void rectanglesTouchingAtCorner_IntersectionCalculated_ReturnsZero() {

        assertThat(TwoRectanglesIntersection.solve(0, 2, 5, 10, 5, 10, 20, 15)).isZero();
    }

    /**
     * <pre>
     *  MAX = Integer.MAX_VALUE
     *
     *                +------------------+ (20,MAX)
     *                |        B         |
     *    +-----------+-----+ (5,MAX/2)  |
     *    |        A  |#####|            |
     *    |           |#####|            |
     *    |           +-----+------------+
     *    |         (2,10)  |
     *    +-----------------+
     *  (0,2)
     *
     *  area = (5 - 2) x (MAX/2 - 10), roughly 1.5 x MAX, which does not fit into an int
     * </pre>
     */
    @Test
    void overlapAreaExceedingIntRange_IntersectionCalculated_ReturnsMinusOne() {

        assertThat(TwoRectanglesIntersection.solve(0, 2, 5, Integer.MAX_VALUE / 2, 2, 10, 20, Integer.MAX_VALUE))
                .isEqualTo(-1);
    }

    /**
     * <pre>
     *  A = B
     *
     *    +-----------------------------------------+ (2000000000,1)
     *    |#########################################|
     *    +-----------------------------------------+
     *  (-2000000000,0)
     *
     *  width = 2000000000 - (-2000000000) = 4000000000, which does not fit into an int,
     *  so area = 4000000000 x 1 does not fit either
     * </pre>
     */
    @Test
    void overlapWidthExceedingIntRange_IntersectionCalculated_ReturnsMinusOne() {

        assertThat(TwoRectanglesIntersection.solve(-2_000_000_000, 0, 2_000_000_000, 1, -2_000_000_000, 0,
                                                   2_000_000_000, 1)).isEqualTo(-1);
    }

    /**
     * <pre>
     *  A = B
     *
     *    +---+ (1,2000000000)
     *    |###|
     *    |###|
     *    |###|
     *    |###|
     *    +---+
     *  (0,-2000000000)
     *
     *  height = 2000000000 - (-2000000000) = 4000000000, which does not fit into an int,
     *  so area = 1 x 4000000000 does not fit either
     * </pre>
     */
    @Test
    void overlapHeightExceedingIntRange_IntersectionCalculated_ReturnsMinusOne() {

        assertThat(TwoRectanglesIntersection.solve(0, -2_000_000_000, 1, 2_000_000_000, 0, -2_000_000_000, 1,
                                                   2_000_000_000)).isEqualTo(-1);
    }

    /**
     * <pre>
     *  A = B
     *
     *    +-------------------+ (2000000000,2000000000)
     *    |###################|
     *    |###################|
     *    |###################|
     *    +-------------------+
     *  (-2000000000,-2000000000)
     *
     *  area = 4000000000 x 4000000000 = 1.6 x 10^19, which does not fit even into a long
     * </pre>
     */
    @Test
    void overlapAreaExceedingLongRange_IntersectionCalculated_ReturnsMinusOne() {

        assertThat(TwoRectanglesIntersection.solve(-2_000_000_000,
                                                   -2_000_000_000,
                                                   2_000_000_000,
                                                   2_000_000_000,
                                                   -2_000_000_000,
                                                   -2_000_000_000,
                                                   2_000_000_000,
                                                   2_000_000_000)).isEqualTo(-1);
    }
}
