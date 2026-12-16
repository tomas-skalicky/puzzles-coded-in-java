package cz.skalicky.puzzle.besttimetobuyandsellstock5;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static cz.skalicky.puzzle.besttimetobuyandsellstock5.PositionType.*;

public class Solution {
    public long maximumProfit(int[] prices, int k) {
        if (prices.length < 2) {
            return 0;
        }

        final List<Map<PositionType, Long>> profitSoFarByCurrentPositionByTransactionCount = new ArrayList<Map<PositionType, Long>>();
        profitSoFarByCurrentPositionByTransactionCount.add(0, new HashMap<>());
        profitSoFarByCurrentPositionByTransactionCount.get(0).put(NONE, 0L);

        profitSoFarByCurrentPositionByTransactionCount.add(1, new HashMap<>());
        profitSoFarByCurrentPositionByTransactionCount.get(1).put(SHORT, (long) prices[0]);
        profitSoFarByCurrentPositionByTransactionCount.get(1).put(PositionType.LONG, (long) -prices[0]);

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
                if (profitSoFarByCurrentPosition.containsKey(PositionType.NONE) && transactionCountIndex < k) {
                    if (transactionCountIndex == maxCurrentTransactionCountIndex) {
                        ++maxCurrentTransactionCountIndex;
                        profitSoFarByCurrentPositionByTransactionCount.add(maxCurrentTransactionCountIndex,
                                                                           new HashMap<>());
                    }
                    var profitSoFarByCurrentPositionBy1MoreTransaction = profitSoFarByCurrentPositionByTransactionCount.get(
                            transactionCountIndex+1);

                    final var newLongProfitSoFar = profitSoFarByCurrentPosition.get(PositionType.NONE) - currentPrice;
                    final var currentLongProfitSoFarBy1MoreTransaction = profitSoFarByCurrentPositionBy1MoreTransaction.get(
                            LONG);
                    profitSoFarByCurrentPositionBy1MoreTransaction.put(LONG,
                                                                       currentLongProfitSoFarBy1MoreTransaction == null
                                                                       ? newLongProfitSoFar
                                                                       : Math.max(newLongProfitSoFar,
                                                                                  currentLongProfitSoFarBy1MoreTransaction));

                    final var newShortProfitSoFar = profitSoFarByCurrentPosition.get(PositionType.NONE) + currentPrice;
                    final var currentShortProfitSoFarBy1MoreTransaction = profitSoFarByCurrentPositionBy1MoreTransaction.get(
                            SHORT);
                    profitSoFarByCurrentPositionBy1MoreTransaction.put(SHORT,
                                                                       currentShortProfitSoFarBy1MoreTransaction == null
                                                                       ? newShortProfitSoFar
                                                                       : Math.max(newShortProfitSoFar,
                                                                                  currentShortProfitSoFarBy1MoreTransaction));
                }

                // Currently I'm LONG
                // -> I can stay LONG. Then, no processing of the map needed.
                // -> I can sell. Then, process all LONGs in the map.
                if (profitSoFarByCurrentPosition.containsKey(PositionType.LONG)) {
                    final var newLongProfitSoFar = profitSoFarByCurrentPosition.get(PositionType.LONG) + currentPrice;
                    final var currentNoneProfitSoFar = profitSoFarByCurrentPosition.getOrDefault(NONE, 0L);
                    profitSoFarByCurrentPosition.put(NONE, Math.max(newLongProfitSoFar, currentNoneProfitSoFar));
                }

                // Currently I'm SHORT
                // -> I can stay SHORT. Then, no processing of the map needed.
                // -> I can buy. Then, process all SHORTs in the map.
                if (profitSoFarByCurrentPosition.containsKey(PositionType.SHORT)) {
                    final var newShortProfitSoFar = profitSoFarByCurrentPosition.get(PositionType.SHORT) - currentPrice;
                    final var currentNoneProfitSoFar = profitSoFarByCurrentPosition.getOrDefault(NONE, 0L);
                    profitSoFarByCurrentPosition.put(NONE, Math.max(newShortProfitSoFar, currentNoneProfitSoFar));
                }
            }
        }

        return findNoHolderMaxProfit(profitSoFarByCurrentPositionByTransactionCount, maxCurrentTransactionCountIndex);
    }

    long findNoHolderMaxProfit(final List<Map<PositionType, Long>> profitSoFarByCurrentPositionByTransactionCount,
                               int maxCurrentTransactionCountIndex) {
        long currentMaxProfit = 0L;
        for (var transactionCountIndex = maxCurrentTransactionCountIndex; transactionCountIndex >= 0; --transactionCountIndex) {
            final var profitSoFarByCurrentPosition = profitSoFarByCurrentPositionByTransactionCount.get(
                    transactionCountIndex);
            if (profitSoFarByCurrentPosition.containsKey(NONE)) {
                currentMaxProfit = Math.max(currentMaxProfit, profitSoFarByCurrentPosition.get(NONE));
            }
        }
        return currentMaxProfit;
    }
}