package cz.skalicky.puzzle.besttimetobuyandsellstock5;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class SolutionTest {

    /**
     * <pre>
     * **Explanation**
     *
     * We can make $14 of profit through 2 transactions:
     *
     * - A normal transaction: buy the stock on day 0 for $1 then sell it on day 2 for
     *   $9.
     * - A short selling transaction: sell the stock on day 3 for $8 then buy back on
     *   day 4 for $2.
     * </pre>
     */
    @Test
    void useCase1() {
        int[] prices = new int[] { 1, 7, 9, 8, 2 };
        int k = 2;

        assertThat(new Solution().maximumProfit(prices, k)).isEqualTo(14);
    }

    /**
     * <pre>
     * **Explanation**
     *
     * We can make $36 of profit through 3 transactions:
     *
     * - A normal transaction: buy the stock on day 0 for $12 then sell it on day 2
     *   for $19.
     * - A short selling transaction: sell the stock on day 3 for $19 then buy back on
     *   day 4 for $8.
     * - A normal transaction: buy the stock on day 5 for $1 then sell it on day 6 for
     *   $19.
     * </pre>
     */
    @Test
    void useCase2() {
        int[] prices = new int[] { 12, 16, 19, 19, 8, 1, 19, 13, 9 };
        int k = 3;

        assertThat(new Solution().maximumProfit(prices, k)).isEqualTo(36);
    }
}
