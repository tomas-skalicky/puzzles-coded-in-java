package cz.skalicky.puzzle.besttimetobuyandsellstockwithtransactionfee;

public class Solution {
    public int maxProfit(int[] prices, int fee) {
        if (prices.length < 1) {
            return 0;
        }

        var currentMin = prices[0];
        var currentMax = currentMin;
        var totalProfit = 0;
        for (int i = 1; i < prices.length; ++i) {
            var currentPrice = prices[i];

            if (currentPrice < currentMax - fee) {
                final var profit = currentMax - currentMin - fee;
                if (profit > 0) {
                    totalProfit += profit;
                }
                currentMin = currentPrice;
                currentMax = currentPrice;
            }

            if (currentPrice < currentMin) {
                currentMin = currentPrice;
            }
            if (currentPrice > currentMax) {
                currentMax = currentPrice;
            }
        }

        final var profit = currentMax - currentMin - fee;
        if (profit > 0) {
            totalProfit += profit;
        }
        return totalProfit;
    }
}
