package cz.skalicky.puzzle.besttimetobuyandsellstock2;

import java.time.Duration;
import java.util.Arrays;
import java.util.Random;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

public class SolutionTest {

    @Test
    void useCase1FromAssignmentDescription() {
        final int[] prices = new int[] { 7, 1, 5, 3, 6, 4 };
        assertThat(new Solution().maxProfit(prices)).isEqualTo(7);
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
        final int[] prices = new int[] { 5, 5, 5 };
        assertThat(new Solution().maxProfit(prices)).isEqualTo(0);
    }

    @Test
    void severalRises_ProfitMaximized_ShouldUseEveryRise() {
        // There is no limit on the number of transactions: 2 + 4 + 9 = 15.
        final int[] prices = new int[] { 1, 3, 1, 5, 1, 10 };
        assertThat(new Solution().maxProfit(prices)).isEqualTo(15);
    }

    @Test
    void risesSeparatedByFlatDaysAndDips_ProfitMaximized_ShouldUseEveryRise() {
        // Rises 3 -> 5, 0 -> 3 and 1 -> 4: 2 + 3 + 3 = 8. The flat days 3, 3 and 0, 0 earn nothing.
        final int[] prices = new int[] { 3, 3, 5, 0, 0, 3, 1, 4 };
        assertThat(new Solution().maxProfit(prices)).isEqualTo(8);
    }

    @Test
    void randomPrices_ProfitMaximized_ShouldMatchBruteForce() {
        final Random random = new Random(42);
        for (int attempt = 0; attempt < 500; attempt++) {
            final int[] prices = random.ints(1 + random.nextInt(10), 0, 10_001).toArray();
            assertThat(new Solution().maxProfit(prices)).as("prices = %s", Arrays.toString(prices))
                                                        .isEqualTo(bruteForceMaxProfit(prices, 0, false));
        }
    }

    @Test
    void maximalInput_ProfitMaximized_ShouldFinishQuickly() {
        // 3 * 10^4 days alternating between 0 and 10^4 give 15_000 rises of 10^4.
        final int[] prices = new int[30_000];
        Arrays.setAll(prices, i -> i % 2 == 0 ? 0 : 10_000);
        final int result = assertTimeoutPreemptively(Duration.ofSeconds(20), () -> new Solution().maxProfit(prices));
        assertThat(result).isEqualTo(150_000_000);
    }

    /**
     * Tries every sequence of actions: on each day either do nothing, or sell (if holding the stock), or buy (if not
     * holding it). Selling and buying again on the same day earns the same as holding, so it is not tried separately.
     */
    private static int bruteForceMaxProfit(final int[] prices, final int day, final boolean holding) {
        if (day == prices.length) {
            return 0;
        }
        final int doNothing = bruteForceMaxProfit(prices, day + 1, holding);
        final int act = holding
                ? prices[day] + bruteForceMaxProfit(prices, day + 1, false)
                : -prices[day] + bruteForceMaxProfit(prices, day + 1, true);
        return Math.max(doNothing, act);
    }
}
