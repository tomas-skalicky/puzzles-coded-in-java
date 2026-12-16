package cz.skalicky.puzzle.besttimetobuyandsellstockusingstrategy;

public class Solution {
    public long maxProfit(int[] prices, int[] strategy, int k) {
        if (prices.length == 0) {
            return 0;
        }

        long profitIfNoChange = calculateProfit(prices, strategy);
        long currentMaxProfit = profitIfNoChange;

        if (k <= prices.length) {
            for (int kStartIndex = 0; kStartIndex < strategy.length - k + 1; ++kStartIndex) {
                long currentProfit = profitIfNoChange;
                for (int i = 0; i < k; ++i) {
                    currentProfit -= (long) prices[kStartIndex + i] * strategy[kStartIndex + i];
                }
                for (int i = k / 2; i < k; ++i) {
                    currentProfit += prices[kStartIndex + i];
                }
                if (currentMaxProfit < currentProfit) {
                    currentMaxProfit = currentProfit;
                }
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
