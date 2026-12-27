/*
 * Alternative solution by qwen4-multilingual (LeetCode 112. path-sum-ii).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d78638fdcffeUJ4NiECKwuG3Nw (LC112 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    // Задача 112 "Path Sum II": найти ВСЕ пути из корня в лист,
    // сумма значений в которых равна targetSum.
    //
    // Идея: DFS с одним разделяемым списком пути и откатом (backtracking).
    // На каждом шаге: кладём значение узла в путь, рекурсивно идём
    // с остатком (targetSum - value). Если узел — лист и остаток стал 0,
    // добавляем копию пути в ответ. На выходе из рекурсии убираем узел —
    // это и есть откат, чтобы список пути оставался корректным для других ветвей.
    //
    // Сложность: O(n) на обход + O(n) в худшем случае на копирование пути
    // (итого O(n * h) для всех ответов, памяти: O(h) стек + путь),
    // h — высота дерева.
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> result = new ArrayList<>();
        dfs(root, targetSum, new ArrayList<>(), result);
        return result;
    }

    private void dfs(TreeNode node, int remaining, List<Integer> path, List<List<Integer>> result) {
        if (node == null) return;

        path.add(node.val);                      // добавляем текущий узел
        remaining -= node.val;

        // лист и сумма сошлась — фиксируем копию пути
        if (node.left == null && node.right == null && remaining == 0) {
            result.add(new ArrayList<>(path));
        }

        dfs(node.left, remaining, path, result);
        dfs(node.right, remaining, path, result);

        path.remove(path.size() - 1);            // откат: убираем узел, идём в другие ветви
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Классический DFS по дереву с одним списком пути и бэктрекингом: add → рекурсия с остатком суммы → проверка листа → remove.
 * - Никаких «поисков в ширину» или дублирования путей — один обход, O(n) по времени, O(h) дополнительной памяти на путь и стек рекурсии.
 * - Known technique (стандартный шаблон backtracking для LeetCode 112), ничего не подглядывал — типовой паттерн, который решается «с листа».
 */
