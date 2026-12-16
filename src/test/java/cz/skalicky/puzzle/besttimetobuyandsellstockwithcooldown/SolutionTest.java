package cz.skalicky.puzzle.besttimetobuyandsellstockwithcooldown;

import java.time.Duration;
import java.util.Arrays;
import java.util.Random;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

public class SolutionTest {

    @Test
    void useCase1FromAssignmentDescription() {
        final int[] prices = new int[] { 1, 2, 3, 0, 2 };
        assertThat(new Solution().maxProfit(prices)).isEqualTo(3);
    }

    @Test
    void useCase2FromAssignmentDescription() {
        final int[] prices = new int[] { 1 };
        assertThat(new Solution().maxProfit(prices)).isEqualTo(0);
    }

    @Test
    void fallingPrices_ProfitMaximized_ShouldBe0() {
        final int[] prices = new int[] { 7, 6, 4, 3, 1 };
        assertThat(new Solution().maxProfit(prices)).isEqualTo(0);
    }

    @Test
    void constantPrices_ProfitMaximized_ShouldBe0() {
        final int[] prices = new int[] { 0, 0, 0 };
        assertThat(new Solution().maxProfit(prices)).isEqualTo(0);
    }

    @Test
    void risingPrices_ProfitMaximized_ShouldUseOneLongTransaction() {
        final int[] prices = new int[] { 1, 2, 3, 4, 5 };
        assertThat(new Solution().maxProfit(prices)).isEqualTo(4);
    }

    @Test
    void cooldownRightAfterSale_ProfitMaximized_ShouldHoldThroughDip() {
        // Without the cooldown: (4 - 1) + (7 - 2) = 8. But after selling on day 1, buying on day 2 is not allowed,
        // so it is better to hold from day 0 to day 3: 7 - 1 = 6.
        final int[] prices = new int[] { 1, 4, 2, 7 };
        assertThat(new Solution().maxProfit(prices)).isEqualTo(6);
    }

    @Test
    void cooldownDayFitsBetweenTransactions_ProfitMaximized_ShouldUseBoth() {
        // Sell on day 1, cool down on day 2, buy on day 3: (4 - 1) + (7 - 2) = 8. This beats holding from day 2:
        // 7 - 0 = 7.
        final int[] prices = new int[] { 1, 4, 0, 2, 7 };
        assertThat(new Solution().maxProfit(prices)).isEqualTo(8);
    }

    @Test
    void cooldownBlocksSeveralRises_ProfitMaximized_ShouldSkipSmallRises() {
        // Without the cooldown: (4 - 1) + (9 - 1) + (6 - 2) = 15. With it, every sale blocks the next cheap day, and
        // the best is a single transaction 9 - 1 = 8.
        final int[] prices = new int[] { 3, 1, 4, 1, 5, 9, 2, 6 };
        assertThat(new Solution().maxProfit(prices)).isEqualTo(8);
    }

    @Test
    void randomPrices_ProfitMaximized_ShouldMatchBruteForce() {
        final Random random = new Random(42);
        for (int attempt = 0; attempt < 500; attempt++) {
            final int[] prices = random.ints(1 + random.nextInt(10), 0, 1_001).toArray();
            assertThat(new Solution().maxProfit(prices)).as("prices = %s", Arrays.toString(prices))
                                                        .isEqualTo(bruteForceMaxProfit(prices, 0, false, false));
        }
    }

    @Test
    void maximalInput_ProfitMaximized_ShouldFinishQuickly() {
        // Prices repeat 0, 1000, 500: buy on the 0, sell on the 1000, cool down on the 500. Each of the 1667 groups of
        // three days (the last one cut short to 0, 1000) earns 1000.
        final int[] pattern = new int[] { 0, 1_000, 500 };
        final int[] prices = new int[5_000];
        Arrays.setAll(prices, i -> pattern[i % 3]);
        final int result = assertTimeoutPreemptively(Duration.ofSeconds(2), () -> new Solution().maxProfit(prices));
        assertThat(result).isEqualTo(1_667_000);
    }

    /**
     * Tries every sequence of actions: on each day either do nothing, or sell (if holding the stock), or buy (if not
     * holding the stock and not cooling down after a sale on the previous day).
     */
    private static int bruteForceMaxProfit(final int[] prices,
                                           final int day,
                                           final boolean holding,
                                           final boolean coolingDown) {
        if (day == prices.length) {
            return 0;
        }
        int best = bruteForceMaxProfit(prices, day + 1, holding, false);
        if (holding) {
            best = Math.max(best, prices[day] + bruteForceMaxProfit(prices, day + 1, false, true));
        } else if (!coolingDown) {
            best = Math.max(best, -prices[day] + bruteForceMaxProfit(prices, day + 1, true, false));
        }
        return best;
    }
}
