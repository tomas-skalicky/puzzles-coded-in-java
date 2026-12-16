package cz.skalicky.puzzle.besttimetobuyandsellstock2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Solution {
    public int maxProfit(int[] prices) {
        if (prices.length < 2) {
            return 0;
        }

        final List<Map<PositionType, Integer>> profitSoFarByCurrentPositionByTransactionCount = new ArrayList<>();
        profitSoFarByCurrentPositionByTransactionCount.add(0, new HashMap<>());
        profitSoFarByCurrentPositionByTransactionCount.get(0).put(PositionType.NONE, 0);

        profitSoFarByCurrentPositionByTransactionCount.add(1, new HashMap<>());
        profitSoFarByCurrentPositionByTransactionCount.get(1).put(PositionType.LONG, -prices[0]);

        var maxCurrentTransactionCountIndex = 1;

        for (int i = 1; i < prices.length; ++i) {
            final var currentPrice = prices[i];

            for (var transactionCountIndex = maxCurrentTransactionCountIndex; transactionCountIndex >= 0; --transactionCountIndex) {
                final var profitSoFarByCurrentPosition = profitSoFarByCurrentPositionByTransactionCount.get(
                        transactionCountIndex);

                // Currently I don't hold
                // -> I can stay NONE. Then, no processing of the map needed.
                // -> I can sell. Then, process all SHORTs in the map.
                // -> I can buy. Then, process all SHORTs in the map.
                if (profitSoFarByCurrentPosition.containsKey(PositionType.NONE)) {
                    if (transactionCountIndex == maxCurrentTransactionCountIndex) {
                        ++maxCurrentTransactionCountIndex;
                        profitSoFarByCurrentPositionByTransactionCount.add(maxCurrentTransactionCountIndex,
                                                                           new HashMap<>());
                    }
                    var profitSoFarByCurrentPositionBy1MoreTransaction = profitSoFarByCurrentPositionByTransactionCount.get(
                            transactionCountIndex + 1);

                    final var newLongProfitSoFar = profitSoFarByCurrentPosition.get(PositionType.NONE) - currentPrice;
                    final var currentLongProfitSoFarBy1MoreTransaction = profitSoFarByCurrentPositionBy1MoreTransaction.get(
                            PositionType.LONG);
                    profitSoFarByCurrentPositionBy1MoreTransaction.put(PositionType.LONG,
                                                                       currentLongProfitSoFarBy1MoreTransaction == null
                                                                       ? newLongProfitSoFar
                                                                       : Math.max(newLongProfitSoFar,
                                                                                  currentLongProfitSoFarBy1MoreTransaction));
                }

                // Currently I'm LONG
                // -> I can stay LONG. Then, no processing of the map needed.
                // -> I can sell. Then, process all LONGs in the map.
                if (profitSoFarByCurrentPosition.containsKey(PositionType.LONG)) {
                    final var newLongProfitSoFar = profitSoFarByCurrentPosition.get(PositionType.LONG) + currentPrice;
                    final var currentNoneProfitSoFar = profitSoFarByCurrentPosition.getOrDefault(PositionType.NONE, 0);
                    profitSoFarByCurrentPosition.put(PositionType.NONE,
                                                     Math.max(newLongProfitSoFar, currentNoneProfitSoFar));
                }
            }
        }

        return findNoHolderMaxProfit(profitSoFarByCurrentPositionByTransactionCount, maxCurrentTransactionCountIndex);
    }

    int findNoHolderMaxProfit(final List<Map<PositionType, Integer>> profitSoFarByCurrentPositionByTransactionCount,
                              int maxCurrentTransactionCountIndex) {
        var currentMaxProfit = 0;
        for (var transactionCountIndex = maxCurrentTransactionCountIndex; transactionCountIndex >= 0; --transactionCountIndex) {
            final var profitSoFarByCurrentPosition = profitSoFarByCurrentPositionByTransactionCount.get(
                    transactionCountIndex);
            if (profitSoFarByCurrentPosition.containsKey(PositionType.NONE)) {
                currentMaxProfit = Math.max(currentMaxProfit, profitSoFarByCurrentPosition.get(PositionType.NONE));
            }
        }
        return currentMaxProfit;
    }
}
