package cz.skalicky.puzzle.besttimetobuyandsellstock4;

import java.time.Duration;
import java.util.Arrays;
import java.util.Random;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

public class SolutionTest {

    @Test
    void useCase1FromAssignmentDescription() {
        final int k = 2;
        final int[] prices = new int[] { 2, 4, 1 };
        assertThat(new Solution().maxProfit(k, prices)).isEqualTo(2);
    }

    @Test
    void useCase2FromAssignmentDescription() {
        final int k = 2;
        final int[] prices = new int[] { 3, 2, 6, 5, 0, 3 };
        assertThat(new Solution().maxProfit(k, prices)).isEqualTo(7);
    }

    @Test
    void k1() {
        final int k = 1;
        final int[] prices = new int[] { 1, 3, 2, 5, 3, 7, 8, 3, 4 };
        assertThat(new Solution().maxProfit(k, prices)).isEqualTo(7);
    }

    @Test
    void k2n5() {
        final int k = 2;
        final int[] prices = new int[] { 1, 3, 2, 5, 3 };
        assertThat(new Solution().maxProfit(k, prices)).isEqualTo(5);
    }

    @Test
    void k2n6() {
        final int k = 2;
        final int[] prices = new int[] { 1, 3, 2, 5, 3, 7 };
        assertThat(new Solution().maxProfit(k, prices)).isEqualTo(8);
    }

    @Test
    void k2n7() {
        final int k = 2;
        final int[] prices = new int[] { 1, 3, 2, 5, 3, 7, 8 };
        assertThat(new Solution().maxProfit(k, prices)).isEqualTo(9);
    }

    @Test
    void k2n8() {
        final int k = 2;
        final int[] prices = new int[] { 1, 3, 2, 5, 3, 7, 8, 3 };
        assertThat(new Solution().maxProfit(k, prices)).isEqualTo(9);
    }

    @Test
    void k2n9() {
        final int k = 2;
        final int[] prices = new int[] { 1, 3, 2, 5, 3, 7, 8, 3, 4 };
        assertThat(new Solution().maxProfit(k, prices)).isEqualTo(9);
    }

    @Test
    void k3() {
        final int k = 3;
        final int[] prices = new int[] { 1, 3, 2, 5, 3, 7, 8, 3, 4 };
        assertThat(new Solution().maxProfit(k, prices)).isEqualTo(10);
    }

    @Test
    void k4() {
        final int k = 4;
        final int[] prices = new int[] { 1, 3, 2, 5, 3, 7, 8, 3, 4 };
        assertThat(new Solution().maxProfit(k, prices)).isEqualTo(11);
    }

    @Test
    void singleDay_ProfitMaximized_ShouldBe0() {
        final int k = 1;
        final int[] prices = new int[] { 5 };
        assertThat(new Solution().maxProfit(k, prices)).isEqualTo(0);
    }

    @Test
    void fallingPrices_ProfitMaximized_ShouldBe0() {
        final int k = 3;
        final int[] prices = new int[] { 7, 6, 4, 3, 1 };
        assertThat(new Solution().maxProfit(k, prices)).isEqualTo(0);
    }

    @Test
    void kIs1_ProfitMaximized_ShouldUseSingleBestTransaction() {
        // Two transactions would give (5 - 1) + (8 - 2) = 10, but only one is allowed: 8 - 1 = 7.
        final int k = 1;
        final int[] prices = new int[] { 1, 5, 2, 8 };
        assertThat(new Solution().maxProfit(k, prices)).isEqualTo(7);
    }

    @Test
    void fewerTransactionsThanRises_ProfitMaximized_ShouldUseOnlyKTransactions() {
        // Rises of 2, 4 and 9, but only two transactions are allowed: (5 - 1) + (10 - 1) = 13.
        final int k = 2;
        final int[] prices = new int[] { 1, 3, 1, 5, 1, 10 };
        assertThat(new Solution().maxProfit(k, prices)).isEqualTo(13);
    }

    @Test
    void moreTransactionsThanRises_ProfitMaximized_ShouldUseEveryRise() {
        // Rises of 2, 4 and 9, and k is large enough for all of them: 2 + 4 + 9 = 15.
        final int k = 100;
        final int[] prices = new int[] { 1, 3, 1, 5, 1, 10 };
        assertThat(new Solution().maxProfit(k, prices)).isEqualTo(15);
    }

    @Test
    void smallDipBetweenRises_ProfitMaximized_ShouldHoldThroughDipWhenKIsShort() {
        // The two biggest rises give (4 - 1) + (9 - 3) = 9, but holding through the dip gives (9 - 1) + (4 - 2) = 10.
        final int k = 2;
        final int[] prices = new int[] { 1, 4, 3, 9, 2, 4 };
        assertThat(new Solution().maxProfit(k, prices)).isEqualTo(10);
    }

    @Test
    void smallDipBetweenRises_ProfitMaximized_ShouldSplitAtDipWhenKAllows() {
        // With a third transaction, every rise can be taken: (4 - 1) + (9 - 3) + (4 - 2) = 11.
        final int k = 3;
        final int[] prices = new int[] { 1, 4, 3, 9, 2, 4 };
        assertThat(new Solution().maxProfit(k, prices)).isEqualTo(11);
    }

    @Test
    void randomPrices_ProfitMaximized_ShouldMatchBruteForce() {
        final Random random = new Random(42);
        for (int attempt = 0; attempt < 500; attempt++) {
            final int k = 1 + random.nextInt(5);
            final int[] prices = random.ints(1 + random.nextInt(10), 0, 1_001).toArray();
            assertThat(new Solution().maxProfit(k, prices)).as("k = %d, prices = %s", k, Arrays.toString(prices))
                                                           .isEqualTo(bruteForceMaxProfit(k, prices, 0, false));
        }
    }

    @Test
    void maximalInput_ProfitMaximized_ShouldFinishQuickly() {
        // Prices alternate between 0 and 1000, which gives 500 rises of 1000. Only k = 100 of them can be taken.
        final int k = 100;
        final int[] prices = new int[1_000];
        Arrays.setAll(prices, i -> i % 2 == 0 ? 0 : 1_000);
        final int result = assertTimeoutPreemptively(Duration.ofSeconds(2), () -> new Solution().maxProfit(k, prices));
        assertThat(result).isEqualTo(100_000);
    }

    /**
     * Tries every sequence of actions: on each day either do nothing, or buy (if not holding the stock and a
     * transaction is left), or sell (if holding the stock).
     */
    private static int bruteForceMaxProfit(final int transactionsLeft,
                                           final int[] prices,
                                           final int day,
                                           final boolean holding) {
        if (day == prices.length) {
            return 0;
        }
        int best = bruteForceMaxProfit(transactionsLeft, prices, day + 1, holding);
        if (holding) {
            best = Math.max(best, prices[day] + bruteForceMaxProfit(transactionsLeft, prices, day + 1, false));
        } else if (transactionsLeft > 0) {
            best = Math.max(best, -prices[day] + bruteForceMaxProfit(transactionsLeft - 1, prices, day + 1, true));
        }
        return best;
    }
}
