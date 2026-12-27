/*
 * Alternative solution by qwen4-multilingual (LeetCode 220. contains-duplicate-iii).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7707d489ffeP70ecc7tuaeKIg (LC220 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    public boolean containsNearbyAlmostDuplicate(int[] nums, int indexDiff, int valueDiff) {
        // Задача 220 "Contains Duplicate III": найти индексы i, j такие,
        // что |i - j| <= indexDiff и |nums[i] - nums[j]| <= valueDiff.
        //
        // Идея (скользящее окно + TreeSet):
        // перед проверкой i в TreeSet лежат ровно значения окна
        // [i - indexDiff, i - 1]. Ближайшие к nums[i] значения в окне —
        // это его floor(nums[i]) и ceiling(nums[i]); если оба дальше
        // valueDiff, то и вообще ни один элемент окна не подойдёт.
        //
        // Важно: valueDiff может быть Integer.MAX_VALUE, а разница двух
        // int-ов — до 2^32-1, поэтому считаем разницу в long (без переполнения).
        // Сложность: O(n log k) по времени, O(k) по памяти, k = indexDiff + 1.
        if (indexDiff == 0) return true; // при i == j разница 0 всегда <= valueDiff

        TreeSet<Integer> window = new TreeSet<>();
        for (int i = 0; i < nums.length; i++) {
            Integer lo = window.floor(nums[i]);   // ближайшее <= nums[i]
            Integer hi = window.ceiling(nums[i]); // ближайшее >= nums[i]
            if (lo != null && (long) nums[i] - lo <= valueDiff) return true;
            if (hi != null && (long) hi - nums[i] <= valueDiff) return true;

            window.add(nums[i]);
            if (i >= indexDiff) window.remove(nums[i - indexDiff]); // элемент вышел из окна
        }
        return false;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **1. Код для вставки:**
 *
 *
 *
 * **2. Резюме:**
 * - Классика: скользящее окно + `TreeSet` (`floor`/`ceiling` — ближайшие кандидаты к `nums[i]`, остальное в окне заведомо дальше).
 * - Сложность: O(n log k) время, O(k) память, где k = indexDiff + 1.
 * - Переполнение закрыто: разница в `long`, корректно при `valueDiff = Integer.MAX_VALUE`; добавлен кейс `indexDiff = 0` → `true` (i == j, разница 0).
 * - Проверено локально: `[1,2,3,1],3,0 → true`; `[1,5,9,1,5,9],2,3 → false`; `[MIN,MAX],1,MAX → false` (математическая разница 2³²−1 > MAX).
 * - Note: `[1,0,1,1],1,0` по определению даёт **true** (i=2, j=3), а не false, как в вашем примере.
 * - Приём известный, ничего не подглядывал.
 */
