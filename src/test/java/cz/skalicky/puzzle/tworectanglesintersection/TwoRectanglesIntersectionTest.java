package cz.skalicky.puzzle.tworectanglesintersection;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class TwoRectanglesIntersectionTest {

    @ParameterizedTest(name = "[{0},{1}]-[{2},{3}] x [{4},{5}]-[{6},{7}] -> {8}")
    @CsvSource({
            "0, 2, 5,         10, 3,  1, 20,         15, 16",
            "0, 2, 5,         10, 5,  1, 20,         15,  0",
            "0, 2, 5,         10, 5, 10, 20,         15,  0",
            "0, 2, 5, 1073741823, 2, 10, 20, 2147483647, -1",
    })
    void solve(final int k, final int l, final int m, final int n, final int p, final int q, final int r,
            final int s, final int expectedArea) {

        assertThat(TwoRectanglesIntersection.solve(k, l, m, n, p, q, r, s)).isEqualTo(expectedArea);
    }
}
