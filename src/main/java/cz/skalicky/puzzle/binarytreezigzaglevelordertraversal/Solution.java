package cz.skalicky.puzzle.binarytreezigzaglevelordertraversal;

import java.util.*;

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 * int val;
 * TreeNode left;
 * TreeNode right;
 * TreeNode() {}
 * TreeNode(int val) { this.val = val; }
 * TreeNode(int val, TreeNode left, TreeNode right) {
 * this.val = val;
 * this.left = left;
 * this.right = right;
 * }
 * }
 */
class Solution {
    public List<List<Integer>> zigzagLevelOrder(final TreeNode root) {
        if (root == null) {
            return Collections.emptyList();
        }

        final var zigzagResult = new ArrayList<List<Integer>>();
        final var queue = new LinkedList<LevelAwareTreeNode>();
        int currentLevel = 0;
        queue.add(new LevelAwareTreeNode(root, currentLevel));

        List<Integer> currentLevelValues = new ArrayList<>();

        var direction = 0;

        while (!queue.isEmpty()) {
            final var nodeToProcess = queue.pollFirst();
            if (nodeToProcess.level() != currentLevel) {
                zigzagResult.add(currentLevel % 2 == 0 ? currentLevelValues : currentLevelValues.reversed());

                currentLevelValues = new ArrayList<>();
                ++currentLevel;
            }
            currentLevelValues.add(nodeToProcess.node().val);

            if (nodeToProcess.node().left != null) {
                queue.add(new LevelAwareTreeNode(nodeToProcess.node().left, currentLevel + 1));
            }
            if (nodeToProcess.node().right != null) {
                queue.add(new LevelAwareTreeNode(nodeToProcess.node().right, currentLevel + 1));
            }
        }

        zigzagResult.add(currentLevel % 2 == 0 ? currentLevelValues : currentLevelValues.reversed());
        return zigzagResult;
    }
}
