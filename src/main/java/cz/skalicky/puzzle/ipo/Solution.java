package cz.skalicky.puzzle.ipo;

import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.TreeMap;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Solution {
    /**
     * n ... the number of available projects = length of `profits` and `capitals` array
     * <p>
     * Idea of the solution:
     * - let us create 2 data structures:
     * - - `profitsByCapital` ... profits of all projects grouped by the initial necessary capital, the capitals ordered ASC
     * - - `profitsOfAffordableNonstartedProjects` ... a MAX heap containing profits of only those projects whose initial
     * capital is <= the current total of the capital
     * - whenever the capital grows, all groups with the capital <= the current total are moved from `profitsByCapital`
     * to the heap, so each project gets into the heap exactly once
     * - the time complexity:
     * - - `O(n * log(n))` for grouping the projects into `profitsByCapital`
     * - - `O(n * log(n))` for all insertions in `profitsOfAffordableNonstartedProjects`
     * - - `O(k * log(n))` for all removals of started projects from `profitsOfAffordableNonstartedProjects`
     * - - `k <= n` leads to the overall `O(n * log(n))`
     */
    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
        final var availableProjectCount = profits.length;
        final TreeMap<Integer, List<Integer>> profitsByCapital = IntStream.range(0, availableProjectCount)
                .boxed()
                .collect(Collectors.groupingBy(i -> capital[i],
                                               TreeMap::new,
                                               Collectors.mapping(i -> profits[i], Collectors.toList())));
        final var profitsOfAffordableNonstartedProjects = new PriorityQueue<Integer>(availableProjectCount,
                                                                                     Comparator.reverseOrder());

        int currentCapital = w;
        final var maxProjectCountToFinish = Math.min(availableProjectCount, k);
        for (int i = 0; i < maxProjectCountToFinish; ++i) {
            while (!profitsByCapital.isEmpty() && profitsByCapital.firstKey() <= currentCapital) {
                profitsOfAffordableNonstartedProjects.addAll(profitsByCapital.pollFirstEntry().getValue());
            }

            if (profitsOfAffordableNonstartedProjects.isEmpty()) {
                return currentCapital;
            } else {
                currentCapital += profitsOfAffordableNonstartedProjects.poll();
            }
        }
        return currentCapital;
    }

}
