package cz.skalicky.puzzle.tapeequilibrium;

public interface TapeEquilibriumSolution {

    /**
     * Splits the tape at every position P (0 &lt; P &lt; N) into a non-empty left and right part and finds
     * the smallest absolute difference between the sums of both parts.
     *
     * <pre>
     *  tape   A[0] ... A[P-1] | A[P] ... A[N-1]
     *         \_____________/   \_____________/
     *            left sum          right sum
     *
     *  result = min over P of |left sum - right sum|
     * </pre>
     *
     * @return the minimal difference, or -1 if the tape has fewer than two elements and cannot be split
     */
    int solution(int[] tape);
}
