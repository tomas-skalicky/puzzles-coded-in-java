package cz.skalicky.puzzle.powerofheroes;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.ForkJoinTask;

public class Solution {
    private static final BigInteger MODULO = BigInteger.valueOf(1_000_000_007);

    public int sumOfPower(final int[] nums) {
        if (nums.length == 0) {
            return 0;
        }

        final var sortedNums = Arrays.stream(nums).sorted().toArray();

        final ForkJoinPool pool = new ForkJoinPool(3);
        try {
            final List<ForkJoinTask<BigInteger>> tasks = new ArrayList<>(sortedNums.length);
            for (int targetGroupSize = 1; targetGroupSize <= sortedNums.length; targetGroupSize++) {
                final int currentTargetGroupSize = targetGroupSize;
                tasks.add(pool.submit(() -> createGroupsAndReturnTheirPowerTotal(sortedNums,
                                                                                 0,
                                                                                 new int[currentTargetGroupSize],
                                                                                 0,
                                                                                 BigInteger.ZERO)));
            }

            BigInteger total = BigInteger.ZERO;
            for (final ForkJoinTask<BigInteger> task : tasks) {
                total = total.add(task.join());
            }
            return total.mod(MODULO).intValue();
        } finally {
            pool.shutdown();
        }
    }

    private BigInteger createGroupsAndReturnTheirPowerTotal(final int[] allHeroes,
                                                            final int firstUnprocessedHeroIndex,
                                                            final int[] groupOfTargetSize,
                                                            final int currentGroupSize,
                                                            final BigInteger interimGroupPowerTotal) {
        if (groupOfTargetSize.length == currentGroupSize) {
            return calculateGroupPower(groupOfTargetSize);
        } else if (firstUnprocessedHeroIndex >= allHeroes.length) {
            return BigInteger.ZERO;
        }

        groupOfTargetSize[currentGroupSize] = allHeroes[firstUnprocessedHeroIndex];
        final BigInteger totalIfCurrentGroupMember = createGroupsAndReturnTheirPowerTotal(allHeroes,
                                                                                          firstUnprocessedHeroIndex + 1,
                                                                                          groupOfTargetSize,
                                                                                          currentGroupSize + 1,
                                                                                          interimGroupPowerTotal);
        final BigInteger totalIfCurrentNotGroupMember = createGroupsAndReturnTheirPowerTotal(allHeroes,
                                                                                             firstUnprocessedHeroIndex + 1,
                                                                                             groupOfTargetSize,
                                                                                             currentGroupSize,
                                                                                             interimGroupPowerTotal);
        return totalIfCurrentGroupMember.add(totalIfCurrentNotGroupMember).add(interimGroupPowerTotal);
    }

    private BigInteger calculateGroupPower(final int[] subGroup) {
        final BigInteger max = BigInteger.valueOf(subGroup[subGroup.length - 1]);
        return max.multiply(max).multiply(BigInteger.valueOf(subGroup[0]));
    }
}
