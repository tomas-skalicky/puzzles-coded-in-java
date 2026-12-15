package cz.skalicky.puzzle.frequencytracker;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

public class FrequencyTrackerTest {

    @Test
    void emptyTracker_Add1Occurrence_Frequency1ShouldBeTrueAndFrequency2ShouldBeFalse() {
        final var frequencyTracker = new FrequencyTracker();

        frequencyTracker.add(3);

        assertThat(frequencyTracker.hasFrequency(1)).isTrue();
        assertThat(frequencyTracker.hasFrequency(2)).isFalse();
    }

    @Test
    void trackerWith1Occurrence_Add1OccurrenceOfTheSameNumber_Frequency1ShouldBeFalseAndFrequency2ShouldBeTrueAndFrequency3ShouldBeFalse() {
        final var frequencyTracker = new FrequencyTracker();
        frequencyTracker.add(3);

        frequencyTracker.add(3);

        assertThat(frequencyTracker.hasFrequency(1)).isFalse();
        assertThat(frequencyTracker.hasFrequency(2)).isTrue();
        assertThat(frequencyTracker.hasFrequency(3)).isFalse();
    }

    @Test
    void emptyTracker_AddAndDeleteFrequency1_Frequency1ShouldBeFalse() {
        FrequencyTracker frequencyTracker = new FrequencyTracker();

        frequencyTracker.add(1); // The data structure now contains [1]
        frequencyTracker.deleteOne(1); // The data structure becomes empty []

        assertThat(frequencyTracker.hasFrequency(1)).isFalse();
    }

    @Test
    void useCase3() {
        FrequencyTracker frequencyTracker = new FrequencyTracker();

        assertThat(frequencyTracker.hasFrequency(2)).isFalse();

        frequencyTracker.add(3);

        assertThat(frequencyTracker.hasFrequency(1)).isTrue();
    }
}
