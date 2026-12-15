package cz.skalicky.puzzle.powerofheroes;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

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
}
