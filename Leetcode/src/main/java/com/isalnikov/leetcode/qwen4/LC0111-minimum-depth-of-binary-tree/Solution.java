/*
 * Alternative solution by qwen4-multilingual (LeetCode 111. minimum-depth-of-binary-tree).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d78651a29fferSuh4msfg8eiDc (LC111 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 111: минимальная глубина бинарного дерева —
    // число узлов на самом коротком пути от корня до БЛИЖАЙШЕГО ЛИСТА (у листа нет детей).
    //
    // Идея рекурсии:
    //   - пустое дерево: глубина 0;
    //   - если один из потомков null, нельзя брать 1 + 0 (пустая сторона — не лист),
    //     поэтому спускаемся только в непустую сторону (иначе классический кейс
    //     [2,null,3,...] дал бы 2 вместо 5);
    //   - иначе оба листа/дерева непусты: 1 + min(лево, право).
    //
    // Сложность: время O(n) — каждый узел посещается один раз,
    // память O(h) на стек рекурсии (h — высота дерева; в вырожденном случае O(n)).
    public int minDepth(TreeNode root) {
        if (root == null) return 0;
        int left = minDepth(root.left);
        int right = minDepth(root.right);
        // Одна сторона пуста — идём только в непустую.
        if (left == 0 || right == 0) return 1 + Math.max(left, right);
        return 1 + Math.min(left, right);
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:** Классическая рекурсия post-order: для узла 1 + min(left,right), но если одна сторона пуста, берём только непустую — иначе листом ошибочно считается «пустой» ребёнок. Сложность O(n) по времени, O(h) по памяти. Это известный стандартный приём для LeetCode 111, без подглядываний.
 */
