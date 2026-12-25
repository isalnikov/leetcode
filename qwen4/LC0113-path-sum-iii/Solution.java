/*
 * Alternative solution by qwen4-multilingual (LeetCode 113. path-sum-iii).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7861fdd7ffeeDerAe1Kwd5TJC (LC113 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 113 "Path Sum III": найти число нисходящих путей
    // (род -> потомок, начало и конец в любой вершине),
    // сумма значений в вершинах которых равна targetSum.
    //
    // Идея (префиксные суммы): путь от корня до текущей вершины —
    // это префиксная сумма cur. Если существует предок, у которого
    // префикс равен cur - targetSum, то участок между ними даёт
    // сумму targetSum. Храним префиксы текущего пути в HashMap
    // (ключ — сумма, значение — сколько раз встречалась).
    // HashMap<Long,...> — т.к. суммы могут выйти за int (значения до 1e9).
    // Отрицательные значения запрещают скользящее окно, поэтому
    // используем именно хеш-таблицу.
    //
    // Сложность: время O(n), память O(n) (глубина рекурсии + таблица).
    public int pathSum(TreeNode root, int targetSum) {
        Map<Long, Integer> prefix = new HashMap<>();
        prefix.put(0L, 1); // пустой префикс: путь от самого корня
        return dfs(root, 0L, targetSum, prefix);
    }

    private int dfs(TreeNode node, long cur, long target, Map<Long, Integer> prefix) {
        if (node == null) return 0;
        cur += node.val;
        // все подходящие пути, заканчивающиеся здесь
        int count = prefix.getOrDefault(cur - target, 0);
        // добавляем текущий префикс
        prefix.merge(cur, 1, Integer::sum);
        // рекурсия в обе стороны
        count += dfs(node.left, cur, target, prefix);
        count += dfs(node.right, cur, target, prefix);
        // бэктрек: убираем префикс, чтобы не «просачивался» в другие ветки
        prefix.merge(cur, -1, Integer::sum);
        return count;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Итог:
 * - Подход: префиксные суммы + HashMap<Long,Integer>, передаваемая вниз по рекурсии (корневой префикс 0 добавлен заранее).
 * - Для каждой вершины считаем `cur - targetSum` и добавляем число совпадений — это все пути, заканчивающиеся в вершине.
 * - Бэктрек обязателен: префиксы живут только на текущем пути.
 * - `long` для сумм — значения до 1e9 при 1000 узлах переполнят `int`.
 * - Сложность: O(n) время, O(n) память.
 * - Known technique (префиксные суммы на дереве), не подглядывал — стандартное решение задачи.
 */
