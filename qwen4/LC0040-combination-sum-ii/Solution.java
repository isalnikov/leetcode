/*
 * Alternative solution by qwen4-multilingual (LeetCode 40. combination-sum-ii).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a71f773ffeoEY04JaaWQB6Bf (LC40 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(candidates); // сортировка: дубликаты становятся соседними
        backtrack(candidates, target, 0, res, new ArrayList<>());
        return res;
    }

    private void backtrack(int[] c, int target, int start,
                           List<List<Integer>> res, List<Integer> cur) {
        if (target == 0) {          // нашли сумму — фиксируем комбинацию
            res.add(new ArrayList<>(cur));
            return;
        }
        for (int i = start; i < c.length; i++) {
            if (c[i] > target) break; // отсортированы — дальше только больше
            // пропуск дубликатов на одном уровне: первый элемент дубля уже использован
            if (i > start && c[i] == c[i - 1]) continue;
            cur.add(c[i]);
            backtrack(c, target - c[i], i + 1, res, cur); // i+1: число используется один раз
            cur.remove(cur.size() - 1);
        }
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:** Классический бэктрекинг. Сортировка делает дубликаты соседними, поэтому пропуск `if (i > start && c[i] == c[i-1]) continue;` на одном уровне гарантирует уникальность комбинаций без доп. структур. Рекурсия идёт с `i+1` — каждое число используется максимум один раз. Дополнительно: `break` при `c[i] > target` отсекает бесперспективные ветки. Сложность: O(2^n) в худшем случае на перебор подмножеств (n ≤ 100, но target ≤ 30 сильно режет дерево), память O(n) на стек и глубину рекурсии. Приём стандартный, ничего не подглядывал.
 */
