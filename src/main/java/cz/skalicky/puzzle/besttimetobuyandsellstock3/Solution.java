package cz.skalicky.puzzle.besttimetobuyandsellstock3;

public class Solution {

    public int maxProfit(final int[] prices) {

        if (prices.length < 2) {
            return 0;
        } else {
            int maxPriceIncreaseSumYet = 0;

            var firstTransactionCalculationData = new FirstTransactionCalculationData(0, prices[0]);
            for (int i = 1; i < prices.length; ++i) {
                firstTransactionCalculationData = findFirstTransactionMaxPriceIncrease(firstTransactionCalculationData,
                                                                                       prices[i]);
                int currentMaxPriceIncreaseSum = firstTransactionCalculationData.currentMaxPriceIncrease() + findMaxPriceIncrease(
                        prices,
                        i,
                        prices.length);
                if (currentMaxPriceIncreaseSum > maxPriceIncreaseSumYet) {
                    maxPriceIncreaseSumYet = currentMaxPriceIncreaseSum;
                }
            }
            return maxPriceIncreaseSumYet;
        }
    }

    private FirstTransactionCalculationData findFirstTransactionMaxPriceIncrease(final FirstTransactionCalculationData calculationData,
                                                                                 final int currentPrice) {
        if (currentPrice < calculationData.currentMinPrice()) {
            return new FirstTransactionCalculationData(calculationData.currentMaxPriceIncrease(), currentPrice);
        } else if (currentPrice > calculationData.currentMinPrice()) {
            var currentPriceIncrease = currentPrice - calculationData.currentMinPrice();
            if (currentPriceIncrease > calculationData.currentMaxPriceIncrease()) {
                return new FirstTransactionCalculationData(currentPriceIncrease,
                                                           calculationData.currentMinPrice());
            }
        }
        return calculationData;
    }

    private int findMaxPriceIncrease(final int[] prices,
                                     final int startPriceIndexIncluded,
                                     final int endPriceIndexExcluded) {
        if (startPriceIndexIncluded >= endPriceIndexExcluded - 1) {
            return 0;
        } else {
            int currentMaxPriceIncrease = 0;
            int currentMinPrice = prices[startPriceIndexIncluded];
            for (int i = startPriceIndexIncluded + 1; i < endPriceIndexExcluded; ++i) {
                final var currentPrice = prices[i];
                if (currentPrice < currentMinPrice) {
                    currentMinPrice = currentPrice;
                } else if (currentPrice > currentMinPrice) {
                    var currentPriceIncrease = currentPrice - currentMinPrice;
                    if (currentPriceIncrease > currentMaxPriceIncrease) {
                        currentMaxPriceIncrease = currentPriceIncrease;
                    }
                }
            }
            return currentMaxPriceIncrease;
        }
    }
}
