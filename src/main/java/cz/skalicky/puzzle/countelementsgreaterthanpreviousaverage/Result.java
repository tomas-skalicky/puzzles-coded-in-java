package cz.skalicky.puzzle.countelementsgreaterthanpreviousaverage;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

public class Result {

    /*
     * Complete the 'countResponseTimeRegressions' function below.
     *
     * The function is expected to return an INTEGER.
     * The function accepts INTEGER_ARRAY responseTimes as parameter.
     */

    public static int countResponseTimeRegressions(List<Integer> responseTimes) {
        if (responseTimes.size() < 2) {
            return 0;
        }

        var greaterThanAverageTimesCount = 0;
        var alreadyProcessedTimeCount = 1;
        var alreadyProcessedTimeSum = BigDecimal.valueOf(responseTimes.getFirst());
        for (int i = 1; i < responseTimes.size(); ++i) {
            final var currentResponseTime = BigDecimal.valueOf(responseTimes.get(i));
            if (currentResponseTime.compareTo(
                    alreadyProcessedTimeSum.divide(BigDecimal.valueOf(alreadyProcessedTimeCount),
                                                   RoundingMode.HALF_UP)) > 0) {
                ++greaterThanAverageTimesCount;
            }
            ++alreadyProcessedTimeCount;
            alreadyProcessedTimeSum = alreadyProcessedTimeSum.add(currentResponseTime);
        }
        return greaterThanAverageTimesCount;
    }
}
