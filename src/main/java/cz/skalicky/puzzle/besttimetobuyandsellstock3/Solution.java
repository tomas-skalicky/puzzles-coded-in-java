package cz.skalicky.puzzle.besttimetobuyandsellstock3;

public class Solution {
    public int maxProfit(final int[] prices) {

        if (prices.length < 2) {
            return 0;
        } else {
            int maxPriceIncreaseSumYet = 0;

            for (int i = 2; i <= prices.length; ++i) {
                int currentMaxPriceIncreaseSum = findMaxPriceIncrease(prices, 0, i) + findMaxPriceIncrease(prices,
                                                                                                           i,
                                                                                                           prices.length);
                if (currentMaxPriceIncreaseSum > maxPriceIncreaseSumYet) {
                    maxPriceIncreaseSumYet = currentMaxPriceIncreaseSum;
                }
            }
            return maxPriceIncreaseSumYet;
        }
    }

    private int findMaxPriceIncrease(final int[] prices,
                                     final int startPriceIndexIncluded,
                                     final int endPriceIndexExcluded) {
        if (startPriceIndexIncluded >= endPriceIndexExcluded - 1) {
            return 0;
        } else {
            int currentMaxPriceIncrease = 0;
            int currentMin = prices[startPriceIndexIncluded];
            for (int i = startPriceIndexIncluded + 1; i < endPriceIndexExcluded; ++i) {
                final var currentPrice = prices[i];
                if (currentMin > currentPrice) {
                    currentMin = currentPrice;
                } else if (currentPrice > currentMin) {
                    var currentPriceIncrease = currentPrice - currentMin;
                    if (currentPriceIncrease > currentMaxPriceIncrease) {
                        currentMaxPriceIncrease = currentPriceIncrease;
                    }
                }
            }
            return currentMaxPriceIncrease;
        }
    }
}
