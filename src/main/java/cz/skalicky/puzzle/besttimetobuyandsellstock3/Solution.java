package cz.skalicky.puzzle.besttimetobuyandsellstock3;

public class Solution {

    public int maxProfit(final int[] prices) {

        if (prices.length < 2) {
            return 0;
        } else {
            final var maxPriceIncreases = calculateMaxPriceIncreases(prices);
            final var maxPriceDecreases = calculateMaxPriceDecreases(prices);

            int maxPriceIncreaseSumYet = 0;

            for (int i = 1; i < prices.length; ++i) {
                int currentMaxPriceIncreaseSum = maxPriceIncreases[i] + ((i + 1) < prices.length
                                                                         ? maxPriceDecreases[i + 1]
                                                                         : 0);
                if (currentMaxPriceIncreaseSum > maxPriceIncreaseSumYet) {
                    maxPriceIncreaseSumYet = currentMaxPriceIncreaseSum;
                }
            }
            return maxPriceIncreaseSumYet;
        }
    }

    private int[] calculateMaxPriceIncreases(final int[] prices) {
        int[] maxPriceIncreases = new int[prices.length];
        maxPriceIncreases[0] = 0;
        int currentMinPrice = prices[0];
        for (int i = 1; i < prices.length; ++i) {
            final var currentPrice = prices[i];
            maxPriceIncreases[i] = Math.max(maxPriceIncreases[i - 1], currentPrice - currentMinPrice);
            if (currentPrice < currentMinPrice) {
                currentMinPrice = currentPrice;
            }
        }
        return maxPriceIncreases;
    }

    private int[] calculateMaxPriceDecreases(final int[] prices) {
        int[] maxPriceDecreases = new int[prices.length];
        maxPriceDecreases[prices.length - 1] = 0;
        int currentMaxPrice = prices[prices.length - 1];
        for (int i = prices.length - 2; i >= 0; --i) {
            final var currentPrice = prices[i];
            maxPriceDecreases[i] = Math.max(maxPriceDecreases[i + 1], currentMaxPrice - currentPrice);
            if (currentPrice > currentMaxPrice) {
                currentMaxPrice = currentPrice;
            }
        }
        return maxPriceDecreases;
    }
}
