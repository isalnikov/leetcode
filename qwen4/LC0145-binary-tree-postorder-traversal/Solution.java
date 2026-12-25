/*
 * Alternative solution by qwen4-multilingual (LeetCode 145. binary-tree-postorder-traversal).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d782f7365ffeZrsyCtxrAgEkQR (LC145 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    // Задача 145: обратный обход бинарного дерева (лево, право, корень), итеративно.
    // Идея: прямой обход «корень-право-лево» (зеркальный preorder) даёт порядок
    // root, right, left. Инвертировав его, получим ровно left, right, root.
    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) return result;

        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);
        // Зеркальный preorder: корень, правый, левый.
        while (!stack.isEmpty()) {
            TreeNode node = stack.pop();
            result.add(node.val);          // добавляем корень первым (потом развернём)
            if (node.left != null) stack.push(node.left);
            if (node.right != null) stack.push(node.right);
        }

        // Разворачиваем: root,right,left -> left,right,root (это и есть постпорядок).
        Collections.reverse(result);
        return result;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Кратко (RU):
 * - Подход: итеративный обход «корень → правый → левый» со стеком, затем разворот списка — классический трюк для постпорядка без второго стека и без указателя lastVisited.
 * - Сложность: время O(n), память O(n) на стек и результат.
 * - Приём хорошо известный (стандартный follow-up к 144/94), без подглядываний — выведен из инверсии порядка обхода.
 */
