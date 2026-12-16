package cz.skalicky.puzzle.binarytreezigzaglevelordertraversal;

import java.time.Duration;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Queue;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

public class SolutionTest {

    @Test
    void useCase1FromAssignmentDescription() {
        final TreeNode root = treeFromLevelOrder(3, 9, 20, null, null, 15, 7);
        assertThat(new Solution().zigzagLevelOrder(root)).isEqualTo(List.of(List.of(3),
                                                                             List.of(20, 9),
                                                                             List.of(15, 7)));
    }

    @Test
    void useCase2FromAssignmentDescription() {
        final TreeNode root = treeFromLevelOrder(1);
        assertThat(new Solution().zigzagLevelOrder(root)).isEqualTo(List.of(List.of(1)));
    }

    @Test
    void useCase3FromAssignmentDescription() {
        final TreeNode root = treeFromLevelOrder();
        assertThat(new Solution().zigzagLevelOrder(root)).isEmpty();
    }

    @Test
    void twoLevels_ZigzagTraversed_ShouldReverseSecondLevel() {
        final TreeNode root = treeFromLevelOrder(1, 2, 3);
        assertThat(new Solution().zigzagLevelOrder(root)).isEqualTo(List.of(List.of(1),
                                                                             List.of(3, 2)));
    }

    @Test
    void fourFullLevels_ZigzagTraversed_ShouldAlternateDirectionOnEveryLevel() {
        //            1
        //      2           3
        //   4     5     6     7
        //  8 9  10 11 12 13 14 15
        final TreeNode root = treeFromLevelOrder(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15);
        assertThat(new Solution().zigzagLevelOrder(root)).isEqualTo(List.of(List.of(1),
                                                                             List.of(3, 2),
                                                                             List.of(4, 5, 6, 7),
                                                                             List.of(15, 14, 13, 12, 11, 10, 9, 8)));
    }

    @Test
    void missingNodesInsideLevel_ZigzagTraversed_ShouldSkipThem() {
        //      1
        //    2   3
        //   4     5
        final TreeNode root = treeFromLevelOrder(1, 2, 3, 4, null, null, 5);
        assertThat(new Solution().zigzagLevelOrder(root)).isEqualTo(List.of(List.of(1),
                                                                             List.of(3, 2),
                                                                             List.of(4, 5)));
    }

    @Test
    void missingNodesInsideReversedLevel_ZigzagTraversed_ShouldSkipThem() {
        //          1
        //      2       3
        //    4   5       7
        //   8       11  14 15
        final TreeNode root = treeFromLevelOrder(1, 2, 3, 4, 5, null, 7, 8, null, null, 11, 14, 15);
        assertThat(new Solution().zigzagLevelOrder(root)).isEqualTo(List.of(List.of(1),
                                                                             List.of(3, 2),
                                                                             List.of(4, 5, 7),
                                                                             List.of(15, 14, 11, 8)));
    }

    @Test
    void leftOnlyChain_ZigzagTraversed_ShouldReturnOneValuePerLevel() {
        final TreeNode root = treeFromLevelOrder(1, 2, null, 3, null, 4);
        assertThat(new Solution().zigzagLevelOrder(root)).isEqualTo(List.of(List.of(1),
                                                                             List.of(2),
                                                                             List.of(3),
                                                                             List.of(4)));
    }

    @Test
    void negativeAndDuplicateValues_ZigzagTraversed_ShouldKeepThem() {
        final TreeNode root = treeFromLevelOrder(-100, 100, -100, 0, 0);
        assertThat(new Solution().zigzagLevelOrder(root)).isEqualTo(List.of(List.of(-100),
                                                                             List.of(-100, 100),
                                                                             List.of(0, 0)));
    }

    @Test
    void maximalCompleteTree_ZigzagTraversed_ShouldFinishQuickly() {
        // A complete tree of 2000 nodes, where node i (in level order) has value i % 201 - 100. Level L holds the
        // nodes 2^L - 1 .. 2^(L+1) - 2, and every odd level is reversed.
        final int nodeCount = 2_000;
        final Integer[] values = new Integer[nodeCount];
        for (int i = 0; i < nodeCount; i++) {
            values[i] = i % 201 - 100;
        }
        final TreeNode root = treeFromLevelOrder(values);

        final List<List<Integer>> expected = new ArrayList<>();
        for (int level = 0, firstIndex = 0; firstIndex < nodeCount; level++, firstIndex = 2 * firstIndex + 1) {
            final List<Integer> levelValues = new ArrayList<>();
            for (int i = firstIndex; i < Math.min(2 * firstIndex + 1, nodeCount); i++) {
                levelValues.add(values[i]);
            }
            if (level % 2 == 1) {
                Collections.reverse(levelValues);
            }
            expected.add(levelValues);
        }

        final List<List<Integer>> result = assertTimeoutPreemptively(Duration.ofSeconds(2),
                                                                     () -> new Solution().zigzagLevelOrder(root));
        assertThat(result).isEqualTo(expected);
    }

    @Test
    void maximalDepthChain_ZigzagTraversed_ShouldReturnOneValuePerLevel() {
        // 2000 nodes, each the right child of the previous one.
        final int nodeCount = 2_000;
        TreeNode root = null;
        final List<List<Integer>> expected = new ArrayList<>();
        for (int i = nodeCount - 1; i >= 0; i--) {
            root = new TreeNode(i % 201 - 100, null, root);
            expected.addFirst(List.of(i % 201 - 100));
        }
        assertThat(new Solution().zigzagLevelOrder(root)).isEqualTo(expected);
    }

    /**
     * Builds a tree from its level-order notation as used by LeetCode: values level by level from left to right, with
     * {@code null} for a missing child. Children are listed only for nodes that exist.
     */
    private static TreeNode treeFromLevelOrder(final Integer... values) {
        if (values.length == 0 || values[0] == null) {
            return null;
        }
        final TreeNode root = new TreeNode(values[0]);
        final Queue<TreeNode> parentsWaitingForChildren = new ArrayDeque<>();
        parentsWaitingForChildren.add(root);
        int index = 1;
        while (index < values.length) {
            final TreeNode parent = parentsWaitingForChildren.remove();
            if (values[index] != null) {
                parent.left = new TreeNode(values[index]);
                parentsWaitingForChildren.add(parent.left);
            }
            index++;
            if (index < values.length && values[index] != null) {
                parent.right = new TreeNode(values[index]);
                parentsWaitingForChildren.add(parent.right);
            }
            index++;
        }
        return root;
    }
}
