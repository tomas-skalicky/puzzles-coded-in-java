package cz.skalicky.puzzle.besttimetobuyandsellstockwithtransactionfee;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class SolutionTest {

    /**
     * <pre>
     * Explanation: The maximum profit can be achieved by:
     * - Buying at prices[0] = 1
     * - Selling at prices[3] = 8
     * - Buying at prices[4] = 4
     * - Selling at prices[5] = 9
     * The total profit is ((8 - 1) - 2) + ((9 - 4) - 2) = 8.
     * </pre>
     */
    @Test
    void useCase1() {
        final var prices = new int[] { 1, 3, 2, 8, 4, 9 };
        final var fee = 2;
        assertThat(new Solution().maxProfit(prices, fee)).isEqualTo(8);
    }

    @Test
    void useCase2() {
        final var prices = new int[] { 1, 3, 7, 5, 10, 3 };
        final var fee = 3;
        assertThat(new Solution().maxProfit(prices, fee)).isEqualTo(6);
    }
}
