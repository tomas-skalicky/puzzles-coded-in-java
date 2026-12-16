package cz.skalicky.puzzle.besttimetobuyandsellstockusingstrategy;

public class Solution {
    public long maxProfit(int[] prices, int[] strategy, int k) {
        if (prices.length == 0) {
            return 0;
        }

        long currentMaxProfit = calculateProfit(prices, strategy);

        if (k <= prices.length) {
            int[] tempStrategy = strategy.clone();
            for (int kStartIndex = 0; kStartIndex < strategy.length - k + 1; ++kStartIndex) {
                for (int i = 0; i < k / 2; ++i) {
                    tempStrategy[kStartIndex + i] = 0;
                }
                for (int i = k / 2; i < k; ++i) {
                    tempStrategy[kStartIndex + i] = 1;
                }
                final var profit = calculateProfit(prices, tempStrategy);
                if (currentMaxProfit < profit) {
                    currentMaxProfit = profit;
                }
                tempStrategy[kStartIndex] = strategy[kStartIndex];
            }
        }
        return currentMaxProfit;
    }

    private long calculateProfit(int[] prices, int[] strategy) {
        var profit = 0L;
        for (int i = 0; i < prices.length; ++i) {
            profit += (long) prices[i] * strategy[i];
        }
        return profit;
    }
}
