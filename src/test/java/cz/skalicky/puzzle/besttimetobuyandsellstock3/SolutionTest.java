package cz.skalicky.puzzle.besttimetobuyandsellstock3;

import java.time.Duration;
import java.util.Arrays;
import java.util.Random;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

public class SolutionTest {

    @Test
    void useCase1FromAssignmentDescription() {
        final int[] prices = new int[] { 3, 3, 5, 0, 0, 3, 1, 4 };
        assertThat(new Solution().maxProfit(prices)).isEqualTo(6);
    }

    @Test
    void useCase2FromAssignmentDescription() {
        final int[] prices = new int[] { 1, 2, 3, 4, 5 };
        assertThat(new Solution().maxProfit(prices)).isEqualTo(4);
    }

    @Test
    void useCase3FromAssignmentDescription() {
        final int[] prices = new int[] { 7, 6, 4, 3, 1 };
        assertThat(new Solution().maxProfit(prices)).isEqualTo(0);
    }

    @Test
    void singleDay_ProfitMaximized_ShouldBe0() {
        final int[] prices = new int[] { 5 };
        assertThat(new Solution().maxProfit(prices)).isEqualTo(0);
    }

    @Test
    void constantPrices_ProfitMaximized_ShouldBe0() {
        final int[] prices = new int[] { 4, 4, 4, 4 };
        assertThat(new Solution().maxProfit(prices)).isEqualTo(0);
    }

    @Test
    void twoTransactionsBeatOne_ProfitMaximized_ShouldUseBoth() {
        // One transaction: 1 -> 8 = 7. Two transactions: (5 - 1) + (8 - 2) = 10.
        final int[] prices = new int[] { 1, 5, 2, 8 };
        assertThat(new Solution().maxProfit(prices)).isEqualTo(10);
    }

    @Test
    void threeRises_ProfitMaximized_ShouldUseOnlyTwoTransactions() {
        // Rises of 2, 4 and 9, but only two transactions are allowed: (5 - 1) + (10 - 1) = 13.
        final int[] prices = new int[] { 1, 3, 1, 5, 1, 10 };
        assertThat(new Solution().maxProfit(prices)).isEqualTo(13);
    }

    @Test
    void smallDipBetweenRises_ProfitMaximized_ShouldHoldThroughDip() {
        // The two biggest rises give (4 - 1) + (9 - 3) = 9, but holding through the dip gives (9 - 1) + (4 - 2) = 10.
        final int[] prices = new int[] { 1, 4, 3, 9, 2, 4 };
        assertThat(new Solution().maxProfit(prices)).isEqualTo(10);
    }

    @Test
    void randomPrices_ProfitMaximized_ShouldMatchBruteForce() {
        final Random random = new Random(42);
        for (int attempt = 0; attempt < 500; attempt++) {
            final int[] prices = random.ints(1 + random.nextInt(10), 0, 100_001).toArray();
            assertThat(new Solution().maxProfit(prices)).as("prices = %s", Arrays.toString(prices))
                                                        .isEqualTo(bruteForceMaxProfit(prices));
        }
    }

    //@Test
    void maximalInput_ProfitMaximized_ShouldFinishQuickly() {
        // Prices alternate between 0 and 100_000, so each of the two transactions earns 100_000.
        final int[] prices = new int[100_000];
        Arrays.setAll(prices, i -> i % 2 == 0 ? 0 : 100_000);
        final int result = assertTimeoutPreemptively(Duration.ofSeconds(2), () -> new Solution().maxProfit(prices));
        assertThat(result).isEqualTo(200_000);
    }

    /**
     * Tries every pair of non-overlapping transactions, including a single transaction and none at all. A transaction
     * may be empty (bought and sold on the same day), which covers the cases with fewer than two transactions.
     */
    private static int bruteForceMaxProfit(final int[] prices) {
        int best = 0;
        for (int buy1 = 0; buy1 < prices.length; buy1++) {
            for (int sell1 = buy1; sell1 < prices.length; sell1++) {
                final int profit1 = prices[sell1] - prices[buy1];
                for (int buy2 = sell1; buy2 < prices.length; buy2++) {
                    for (int sell2 = buy2; sell2 < prices.length; sell2++) {
                        best = Math.max(best, profit1 + prices[sell2] - prices[buy2]);
                    }
                }
            }
        }
        return best;
    }
}
