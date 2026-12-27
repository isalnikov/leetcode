/*
 * Alternative solution by qwen4-multilingual (LeetCode 337. house-robber-iii).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d56e8862effeSH04QIY9mXojCN (LC337 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 337 «Ограбление домов III»:
    // дано бинарное дерево, в узлах — деньги. нельзя грабить два
    // связанных узла (родитель-потомок). вернуть максимум.
    //
    // Идея: для каждого узла считаем пару (robbed, notRobbed):
    //  - robbed  = грабим этот узел: берём его значение + NOTROBBY наших детей;
    //  - notRobbed = не грабим: max из пары каждого ребёнка.
    // Ответ — max пары для корня. Каждый узел посещается один раз: O(n).
    public int rob(TreeNode root) {
        int[] res = dfs(root);
        return Math.max(res[0], res[1]);
    }

    // dfs возвращает {robbed, notRobbed} для поддерева узла.
    // Вычисляем детей один раз, мемоизация не нужна — каждый узел
    // обрабатывается ровно один раз (чистый пост-порядок DFS).
    private int[] dfs(TreeNode node) {
        if (node == null) return new int[]{0, 0};
        int[] l = dfs(node.left);   // пара для левого потомка
        int[] r = dfs(node.right);  // пара для правого потомка
        // грабим текущий: дети не могут быть ограблены
        int robbed = node.val + l[1] + r[1];
        // не грабим: каждый ребёнок — максимум из своей пары
        int notRobbed = Math.max(l[0], l[1]) + Math.max(r[0], r[1]);
        return new int[]{robbed, notRobbed};
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:**
 * - Классический DP на деревьях: для каждого узла пара `{robbed, notRobbed}`, рекурсия в пост-порядке, ответ — `max` пары корня.
 * - Сложность: время O(n), память O(h) на стек рекурсии (до O(n) в выродившемся дереве); мемоизация не требуется, так как каждый узел посещается один раз.
 * - Использована известная техника (tree DP / граф-динамическое программирование), ничего не подглядывал — стандартный приём для 337-й.
 */
