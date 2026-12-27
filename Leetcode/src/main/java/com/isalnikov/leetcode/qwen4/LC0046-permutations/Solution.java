/*
 * Alternative solution by qwen4-multilingual (LeetCode 46. permutations).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a680536ffe7ULJREVd70e2Ba (LC46 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

// Задача 46 (Permutations): Given an array of distinct integers,
// generate and return all permutations of its elements.
//
// Idea: backtrack — at each step we try appending an element
// that hasn't been used yet (marked in used[]). When the length
// of the current path reaches n — we've built a full permutation,
// add a copy of the path to the answer and backtrack.
//
// Complexity: Time  O(n * n!)  — n! permutations, copying each costs O(n);
// Space O(n) for used[] and the path (excluding output).
class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        dfs(nums, new boolean[nums.length], new ArrayList<>(), result);
        return result;
    }

    private void dfs(int[] nums, boolean[] used, List<Integer> path,
                     List<List<Integer>> result) {
        // Base case: a full permutation has been collected.
        if (path.size() == nums.length) {
            result.add(new ArrayList<>(path));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (used[i]) continue;           // Skip already used element.
            used[i] = true;                  // Choose.
            path.add(nums[i]);
            dfs(nums, used, path, result);   // Explore.
            path.remove(path.size() - 1);    // Undo (backtrack).
            used[i] = false;
        }
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:**
 * - Классический бэктрекинг с массивом `used[]` и общим `path`: на каждом шаге добавляем неиспользованный элемент, при длине n — фиксируем перестановку и откатываемся.
 * - Время: O(n · n!), память: O(n) без учёта выхода — оптимально, так как выход сам по себе занимает n! · n.
 * - Использована известная стандартная техника (шаблон перестановок), без подглядываний; для n ≤ 6 это самая очевидная и эффективная схема.
 */
