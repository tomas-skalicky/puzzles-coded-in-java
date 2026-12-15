package cz.skalicky.puzzle.powerofheroes;

import java.util.Arrays;

/**
 * Sorts the heroes into {@code a}, then makes one pass over them, treating each hero {@code a[i]} in turn as the
 * maximum of a group.
 * <p>
 * Both formulas in the loop come from one quantity:
 * <blockquote>
 * {@code minSum} = the sum of the minimums of all non-empty subsets of the heroes before {@code i}, that is, of
 * {@code a[0..i-1]}.
 * </blockquote>
 *
 * <h2>Why {@code a[i]^2 * (a[i] + minSum)}</h2>
 * Every group whose maximum is {@code a[i]} can be written as {@code {a[i]} ∪ S}, where {@code S} is any subset of the
 * earlier heroes {@code a[0..i-1]}. The array is sorted, so adding earlier heroes never changes the maximum. Each of
 * these groups has power {@code a[i]^2 * min}, so {@code a[i]^2} factors out and only the sum of the minimums is
 * needed:
 * <ul>
 * <li><b>{@code S} is empty:</b> the group is {@code {a[i]}}, and its minimum is {@code a[i]}.</li>
 * <li><b>{@code S} is not empty:</b> {@code a[i]} is at least as large as everything in {@code S}, so the minimum of
 * {@code {a[i]} ∪ S} is just {@code min(S)}. Summed over all non-empty {@code S}, that is exactly {@code minSum}.</li>
 * </ul>
 * So the minimums add up to {@code a[i] + minSum}, and the groups with maximum {@code a[i]} add up to
 * {@code a[i]^2 * (a[i] + minSum)}.
 *
 * <h2>Why {@code 2 * minSum + a[i]}</h2>
 * After processing {@code a[i]}, {@code minSum} has to cover the subsets of {@code a[0..i]} instead of
 * {@code a[0..i-1]}. Those subsets fall into three kinds:
 * <ol>
 * <li><b>Subsets without {@code a[i]}:</b> the old subsets, with minimums unchanged. They contribute
 * {@code minSum}.</li>
 * <li><b>An old non-empty subset plus {@code a[i]}:</b> adding the largest element doesn't change the minimum. They
 * contribute {@code minSum} again.</li>
 * <li><b>{@code {a[i]}} alone:</b> it contributes {@code a[i]}.</li>
 * </ol>
 * Together that's {@code minSum + minSum + a[i] = 2 * minSum + a[i]}. Equivalently,
 * {@code minSum = sum over j < i of a[j] * 2^(i-j-1)}: there are {@code 2^(i-j-1)} subsets of the earlier heroes whose
 * minimum is {@code a[j]}.
 *
 * <h2>Example: {@code [2, 1, 4]}, sorted to {@code [1, 2, 4]}</h2>
 * <table>
 * <caption>One pass over the sorted heroes</caption>
 * <tr><th>{@code a[i]}</th><th>{@code minSum} before</th><th>groups with max {@code a[i]}</th>
 * <th>contribution {@code a[i]^2 * (a[i] + minSum)}</th><th>{@code minSum} after</th></tr>
 * <tr><td>1</td><td>0</td><td>{@code [1]}</td><td>1 * (1 + 0) = 1</td><td>2 * 0 + 1 = 1</td></tr>
 * <tr><td>2</td><td>1</td><td>{@code [2]}, {@code [1,2]}</td><td>4 * (2 + 1) = 12</td><td>2 * 1 + 2 = 4</td></tr>
 * <tr><td>4</td><td>4</td><td>{@code [4]}, {@code [1,4]}, {@code [2,4]}, {@code [1,2,4]}</td>
 * <td>16 * (4 + 4) = 128</td><td>-</td></tr>
 * </table>
 * Total: 1 + 12 + 128 = 141. In the last row, the minimums of {@code [1,4]}, {@code [2,4]} and {@code [1,2,4]} are 1, 2
 * and 1. They add up to 4, which is the {@code minSum} that came from the earlier subsets {@code {1}}, {@code {2}} and
 * {@code {1,2}}.
 *
 * <h2>Equal values</h2>
 * Inputs such as {@code [1, 1, 1]} still work. Each group is counted once, with the "maximum" being its member at the
 * highest position in the sorted array. Every earlier hero is still {@code <= a[i]}, so the argument above holds.
 *
 * <h2>Arithmetic</h2>
 * Everything is kept modulo {@code 10^9 + 7} in {@code long}s. Every stored value is below that modulo, so each product
 * stays below {@code 10^18} and cannot overflow.
 *
 * <h2>Complexity</h2>
 * Time: O(N log N) for the sort, plus O(N) for the pass. Space: O(N) for the sorted copy.
 */
public class Solution {
    private static final long MODULO = 1_000_000_007L;

    public int sumOfPower(final int[] nums) {
        final int[] sortedNums = nums.clone();
        Arrays.sort(sortedNums);

        long total = 0;
        long minSum = 0;
        for (final int num : sortedNums) {
            final long max = num % MODULO;
            final long maxSquared = max * max % MODULO;
            total = (total + maxSquared * ((max + minSum) % MODULO)) % MODULO;
            minSum = (2 * minSum + max) % MODULO;
        }
        return (int) total;
    }
}
