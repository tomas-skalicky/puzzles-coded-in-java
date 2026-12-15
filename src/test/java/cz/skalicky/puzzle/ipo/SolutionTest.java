package cz.skalicky.puzzle.ipo;

import java.time.Duration;
import java.util.Arrays;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

public class SolutionTest {

    @Test
    void useCase1FromAssignmentDescription() {
        final int k = 2;
        final int w = 0;
        final int[] profits = new int[] { 1, 2, 3 };
        final int[] capital = new int[] { 0, 1, 1 };
        assertThat(new Solution().findMaximizedCapital(k, w, profits, capital)).isEqualTo(4);
    }

    @Test
    void useCase2FromAssignmentDescription() {
        final int k = 3;
        final int w = 0;
        final int[] profits = new int[] { 1, 2, 3 };
        final int[] capital = new int[] { 0, 1, 2 };
        assertThat(new Solution().findMaximizedCapital(k, w, profits, capital)).isEqualTo(6);
    }

    @Test
    void noProjectAffordable_CapitalMaximized_ShouldStayInitialCapital() {
        final int k = 2;
        final int w = 3;
        final int[] profits = new int[] { 5, 7 };
        final int[] capital = new int[] { 4, 10 };
        assertThat(new Solution().findMaximizedCapital(k, w, profits, capital)).isEqualTo(w);
    }

    @Test
    void moreAffordableProjectsThanK_CapitalMaximized_ShouldPickMostProfitable() {
        final int k = 1;
        final int w = 0;
        final int[] profits = new int[] { 1, 3, 2 };
        final int[] capital = new int[] { 0, 0, 0 };
        assertThat(new Solution().findMaximizedCapital(k, w, profits, capital)).isEqualTo(3);
    }

    @Test
    void kGreaterThanNumberOfProjects_CapitalMaximized_ShouldFinishEachProjectOnlyOnce() {
        final int k = 5;
        final int w = 0;
        final int[] profits = new int[] { 1, 2 };
        final int[] capital = new int[] { 0, 0 };
        assertThat(new Solution().findMaximizedCapital(k, w, profits, capital)).isEqualTo(3);
    }

    @Test
    void projectStarted_CapitalMaximized_ShouldNotSpendMinimumCapital() {
        // The minimum capital is only a threshold: after the first project the capital is 1 + 2 = 3, which unlocks
        // the second project.
        final int k = 2;
        final int w = 1;
        final int[] profits = new int[] { 2, 5 };
        final int[] capital = new int[] { 1, 3 };
        assertThat(new Solution().findMaximizedCapital(k, w, profits, capital)).isEqualTo(8);
    }

    @Test
    void profitUnlocksMoreProfitableProject_CapitalMaximized_ShouldPickUnlockedProject() {
        // Only the project with profit 1 is affordable at first. It unlocks the projects with profits 2 and 10, and
        // the one with profit 10 is the better second pick.
        final int k = 2;
        final int w = 0;
        final int[] profits = new int[] { 1, 2, 10 };
        final int[] capital = new int[] { 0, 1, 1 };
        assertThat(new Solution().findMaximizedCapital(k, w, profits, capital)).isEqualTo(11);
    }

    @Test
    void maximalInput_CapitalMaximized_ShouldFinishQuickly() {
        final int n = 100_000;
        final int k = 100_000;
        final int w = 0;
        final int[] profits = new int[n];
        Arrays.fill(profits, 10_000);
        final int[] capital = new int[n];
        final int result = assertTimeoutPreemptively(Duration.ofSeconds(2),
                                                     () -> new Solution().findMaximizedCapital(k, w, profits, capital));
        assertThat(result).isEqualTo(1_000_000_000);
    }

    @Test
    void kAndInitialCapital50000_CapitalMaximized_ShouldUnlockOneProjectPerFinishedProject() {
        // Project i needs capital i and brings profit 1. Projects 0..50_000 are affordable from the start, and each
        // finished project unlocks the next one, so all 50_000 picks succeed: 50_000 + 50_000 * 1 = 100_000.
        final int n = 100_000;
        final int k = 50_000;
        final int w = 50_000;
        final int[] profits = new int[n];
        Arrays.fill(profits, 1);
        final int[] capital = new int[n];
        Arrays.setAll(capital, i -> i);
        final int result = assertTimeoutPreemptively(Duration.ofSeconds(2),
                                                     () -> new Solution().findMaximizedCapital(k, w, profits, capital));
        assertThat(result).isEqualTo(100_000);
    }
}
