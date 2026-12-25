/*
 * Alternative solution by qwen4-multilingual (LeetCode 236. lowest-common-ancestor-of-a-binary-tree).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d76e70a81ffeMlbBDX8wGi9Anu (LC236 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
/*
 * Задача 236 — Lowest Common Ancestor of a Binary Tree (LeetCode, Medium).
 *
 * Дано бинарное дерево (НЕ BST) и два узла p и q (оба гарантированно есть в
 * дереве). Нужно найти их низшего общего предка (LCA) — самый глубокий узел,
 * который содержит p и q как потомков (узел может быть собственным предком).
 *
 * Идея рекурсии (пост-порядок, сверху вниз):
 *  - Если текущий узел = null, или это p, или это q — возвращаем его.
 *    (Когда попадём в сам p или q, спускаться дальше не нужно: если второй
 *    узел лежит глубже, предком уже будет этот узел; если выше — предок
 *    определится на уровне выше, где найдутся обе ветки.)
 *  - Рекурсивно ищем в левом и правом поддереве.
 *  - Если найдены ОБЕ части (left != null && right != null) — значит p и q
 *    разделились здесь: текущий узел и есть LCA.
 *  - Иначе поднимаем то, что нашли (left или right), вверх.
 *
 * Сложность: время O(n) — каждый узел посещается один раз;
 * память O(h) — глубина стека рекурсии (h — высота дерева, в худшем случае O(n)).
 */
class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        // База рекурсии: дошли до листа (null) или нашли один из искомых узлов
        if (root == null || root == p || root == q) {
            return root;
        }

        // Ищем p и q в обоих поддеревьях
        TreeNode left = lowestCommonAncestor(root.left, p, q);
        TreeNode right = lowestCommonAncestor(root.right, p, q);

        // Если найдено в обеих ветках — текущий узел раздваивает p и q, он и есть LCA
        if (left != null && right != null) {
            return root;
        }

        // Иначе поднимаем найденный узел (или null, если не нашли ничего)
        return left != null ? left : right;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * Классический рекурсивный LCA: поиск в порядке «пост-обход» с ранним возвратом при совпадении с p или q.-if Ветки Если Идея и известная (стандартное решение LeetCode 236, ничего не подглядывал — это канонический приём). Время — O(n), память — O(h) на стек рекурсии. Альтернатива с родителями/хешами не нужна — рекурсия оптимальна по времени и проще.
 */
