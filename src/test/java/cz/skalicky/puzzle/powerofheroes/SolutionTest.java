package cz.skalicky.puzzle.powerofheroes;

import java.math.BigInteger;
import java.time.Duration;
import java.util.Arrays;
import java.util.Random;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

public class SolutionTest {

    @Test
    void emptyGroup_GroupPowersSummed_ShouldBe0() throws InterruptedException {
        final int[] nums = new int[] {};
        assertThat(new Solution().sumOfPower(nums)).isEqualTo(0);
    }

    @Test
    void groupOfSize1_GroupPowersSummed_ShouldBeHeroPowerToPower3() throws InterruptedException {
        final int heroPower = 4;
        final int[] nums = new int[] { heroPower };
        assertThat(new Solution().sumOfPower(nums)).isEqualTo(heroPower * heroPower * heroPower);
    }

    @Test
    void useCase1FromAssignmentDescription() throws InterruptedException {
        final int[] nums = new int[] { 2, 1, 4 };
        assertThat(new Solution().sumOfPower(nums)).isEqualTo(141);
    }

    @Test
    void useCase2FromAssignmentDescription() throws InterruptedException {
        final int[] nums = new int[] { 1, 1, 1 };
        assertThat(new Solution().sumOfPower(nums)).isEqualTo(7);
    }

    @Test
    void randomInputs_GroupPowersSummed_ShouldMatchBruteForce() {
        final Random random = new Random(42);
        for (int attempt = 0; attempt < 500; attempt++) {
            final int[] nums = random.ints(1 + random.nextInt(12), 1, 1_000_000_001).toArray();
            assertThat(new Solution().sumOfPower(nums)).as("nums = %s", Arrays.toString(nums))
                                                       .isEqualTo(bruteForceSumOfPower(nums));
        }
    }

    @Test
    void maximalInput_GroupPowersSummed_ShouldFinishQuickly() {
        final int[] nums = new Random(7).ints(100_000, 1, 1_000_000_001).toArray();
        final int result = assertTimeoutPreemptively(Duration.ofSeconds(2), () -> new Solution().sumOfPower(nums));
        assertThat(result).isBetween(0, 1_000_000_006);
    }

    private static int bruteForceSumOfPower(final int[] nums) {
        BigInteger total = BigInteger.ZERO;
        for (int mask = 1; mask < 1 << nums.length; mask++) {
            long max = Long.MIN_VALUE;
            long min = Long.MAX_VALUE;
            for (int i = 0; i < nums.length; i++) {
                if ((mask & 1 << i) != 0) {
                    max = Math.max(max, nums[i]);
                    min = Math.min(min, nums[i]);
                }
            }
            final BigInteger bigMax = BigInteger.valueOf(max);
            total = total.add(bigMax.multiply(bigMax).multiply(BigInteger.valueOf(min)));
        }
        return total.mod(BigInteger.valueOf(1_000_000_007)).intValue();
    }
}
