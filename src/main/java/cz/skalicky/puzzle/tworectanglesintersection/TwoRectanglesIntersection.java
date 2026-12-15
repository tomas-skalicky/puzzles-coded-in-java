package cz.skalicky.puzzle.tworectanglesintersection;

public class TwoRectanglesIntersection {

    private static class Point {
        private final int x;
        private final int y;

        private Point(final int x, final int y) {
            this.x = x;
            this.y = y;
        }
    }

    /**
     * Calculates the area of the intersection of two axis-aligned rectangles, each given by its lower-left
     * and upper-right corner.
     *
     * <pre>
     *                  +------------------+ (r,s)
     *                  |        2         |
     *    +-------------+-------+ (m,n)    |
     *    |        1    |#######|          |
     *    |             |#######|          |
     *    |             +-------+----------+
     *    |           (p,q)     |
     *    +---------------------+
     *  (k,l)
     *
     *  # = intersection, width = min(m,r) - max(k,p), height = min(n,s) - max(l,q)
     * </pre>
     *
     * @return the intersection area; 0 if the rectangles do not overlap or only touch; -1 if the area does
     * not fit into an {@code int}
     */
    static int solve(final int k, final int l, final int m, final int n, final int p, final int q,
                     final int r, final int s) {
        final Point rectangle1LowerLeft = new Point(k, l);
        final Point rectangle1UpperRight = new Point(m, n);
        final Point rectangle2LowerLeft = new Point(p, q);
        final Point restangle2UpperRight = new Point(r, s);

        final int lowerLeftX = Math.max(rectangle1LowerLeft.x, rectangle2LowerLeft.x);
        final int lowerLeftY = Math.max(rectangle1LowerLeft.y, rectangle2LowerLeft.y);
        final Point intersectionLowerLeft = new Point(lowerLeftX, lowerLeftY);

        final int upperRightX = Math.min(rectangle1UpperRight.x, restangle2UpperRight.x);
        final int upperRightY = Math.min(rectangle1UpperRight.y, restangle2UpperRight.y);
        final Point intersectionUpperRight = new Point(upperRightX, upperRightY);

        if ((intersectionLowerLeft.x >= intersectionUpperRight.x)
                || (intersectionLowerLeft.y >= intersectionUpperRight.y)) {
            return 0;
        } else {
            // long: the difference of two ints can exceed the int range
            final long length = (long) intersectionUpperRight.x - intersectionLowerLeft.x;
            final long high = (long) intersectionUpperRight.y - intersectionLowerLeft.y;
            // Both sides are at least 1, so a side outside the int range makes the area too big as well.
            // Checking it first keeps the product below 2^62, so it cannot overflow the long.
            if (length > Integer.MAX_VALUE || high > Integer.MAX_VALUE) {
                return -1;
            }
            final long product = length * high;
            if (product > Integer.MAX_VALUE) {
                return -1;
            } else {
                return (int) product;
            }
        }
    }

}
