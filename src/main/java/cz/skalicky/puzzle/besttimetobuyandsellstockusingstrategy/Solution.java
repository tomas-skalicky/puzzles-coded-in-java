package cz.skalicky.puzzle.besttimetobuyandsellstockusingstrategy;

public class Solution {
    public long maxProfit(int[] prices, int[] strategy, int k) {
        if (prices.length == 0) {
            return 0;
        }

        var profitIfNoChange = calculateProfit(prices, strategy);
        var currentMaxProfit = profitIfNoChange;

        if (k > 0 && k <= prices.length) {
            var kStartIndex = 0;
            var currentProfit = profitIfNoChange;
            for (var i = 0; i < k; ++i) {
                currentProfit -= (long) prices[kStartIndex + i] * strategy[kStartIndex + i];
            }
            for (var i = k / 2; i < k; ++i) {
                currentProfit += prices[kStartIndex + i];
            }
            if (currentMaxProfit < currentProfit) {
                currentMaxProfit = currentProfit;
            }

            for (kStartIndex = 1; kStartIndex < strategy.length - k + 1; ++kStartIndex) {
                var previousKStartIndex = kStartIndex - 1;
                currentProfit += (long) prices[previousKStartIndex] * strategy[previousKStartIndex];

                var currentKHalfIndex = kStartIndex + k / 2 - 1;
                currentProfit -= prices[currentKHalfIndex];

                var currentKEndIndex = kStartIndex + k - 1;
                currentProfit -= (long) prices[currentKEndIndex] * strategy[currentKEndIndex];
                currentProfit += prices[currentKEndIndex];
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
