package cz.skalicky.puzzle.besttimetobuyandsellstockusingstrategy;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class SolutionTest {

    /**
     * <pre>
     * **Explanation**
     *
     * | Modification  | Strategy     | Profit Calculation                                    | Profit |
     * |---------------|--------------|-------------------------------------------------------|-------:|
     * | Original      | `[-1, 0, 1]` | `(-1 × 4) + (0 × 2) + (1 × 8) = -4 + 0 + 8`           |      4 |
     * | Modify [0, 1] | `[0, 1, 1]`  | `(0 × 4) + (1 × 2) + (1 × 8) = 0 + 2 + 8`             |     10 |
     * | Modify [1, 2] | `[-1, 0, 1]` | `(-1 × 4) + (0 × 2) + (1 × 8) = -4 + 0 + 8`           |      4 |
     *
     * Thus, the maximum possible profit is `10`, which is achieved by modifying the
     * subarray `[0, 1]`.
     * </pre>
     */
    @Test
    void useCase1() {
        var prices = new int[] { 4, 2, 8 };
        var strategy = new int[] { -1, 0, 1 };
        var k = 2;

        assertThat(new Solution().maxProfit(prices, strategy, k)).isEqualTo(10);
    }

    /**
     * <pre>
     * **Explanation**
     *
     * | Modification  | Strategy    | Profit Calculation                                    | Profit |
     * |---------------|-------------|-------------------------------------------------------|-------:|
     * | Original      | `[1, 1, 0]` | `(1 × 5) + (1 × 4) + (0 × 3) = 5 + 4 + 0`             |      9 |
     * | Modify [0, 1] | `[0, 1, 0]` | `(0 × 5) + (1 × 4) + (0 × 3) = 0 + 4 + 0`             |      4 |
     * | Modify [1, 2] | `[1, 0, 1]` | `(1 × 5) + (0 × 4) + (1 × 3) = 5 + 0 + 3`             |      8 |
     *
     * Thus, the maximum possible profit is `9`, which is achieved without any
     * modification.
     * </pre>
     */
    @Test
    void useCase2() {
        var prices = new int[] { 5, 4, 3 };
        var strategy = new int[] { 1, 1, 0 };
        var k = 2;

        assertThat(new Solution().maxProfit(prices, strategy, k)).isEqualTo(9);
    }

    @Test
    void useCase3() {
        var prices = new int[] { 5, 8 };
        var strategy = new int[] { -1, -1 };
        var k = 2;

        assertThat(new Solution().maxProfit(prices, strategy, k)).isEqualTo(8);
    }

    @Test
    void useCase4() {
        var prices = new int[] { 4, 7, 13 };
        var strategy = new int[] { -1, -1, 0 };
        var k = 2;

        assertThat(new Solution().maxProfit(prices, strategy, k)).isEqualTo(9);
    }
}
