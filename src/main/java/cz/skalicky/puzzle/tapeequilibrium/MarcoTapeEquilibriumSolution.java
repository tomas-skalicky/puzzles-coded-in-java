package cz.skalicky.puzzle.tapeequilibrium;

import java.util.Arrays;

class MarcoTapeEquilibriumSolution implements TapeEquilibriumSolution {

    @Override
    public int solution(int[] A) {

        if (A.length < 2) {
            return -1;
        }

        int sum = Arrays.stream(A).parallel().sum();
        // parallelPrefix works in place, so compute the prefix sums on a copy to keep the caller's array intact
        int[] prefixSums = A.clone();
        Arrays.parallelPrefix(prefixSums, Integer::sum);
        return Arrays.stream(prefixSums).parallel().limit(A.length - 1).map(i -> Math.abs(sum - 2 * i)).min()
                .getAsInt();
    }

}
