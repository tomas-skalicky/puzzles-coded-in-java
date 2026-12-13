package cz.skalicky.puzzle.countelementsgreaterthanpreviousaverage;

import org.assertj.core.util.Lists;
import org.junit.jupiter.api.Test;

import java.util.Collections;

import static org.assertj.core.api.Assertions.assertThat;

public class ResultTest {

    @Test
    void calculate_ZeroResponseTimes_Zero() {
        assertThat(Result.countResponseTimeRegressions(Collections.emptyList())).isEqualTo(0);
    }

    @Test
    void calculate_OneResponseTime_Zero() {
        assertThat(Result.countResponseTimeRegressions(Collections.singletonList(100))).isEqualTo(0);
    }

    @Test
    void calculate_MoreThanOneResponseTimesWithIncreasingRegression_PositiveNumber() {
        assertThat(Result.countResponseTimeRegressions(Lists.list(100, 200, 150, 300))).isEqualTo(2);
    }
}
