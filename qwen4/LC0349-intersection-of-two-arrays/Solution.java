/*
 * Alternative solution by qwen4-multilingual (LeetCode 349. intersection-of-two-arrays).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d56dcfbd8ffeBq4vIX3T8EVkit (LC349 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    // Задача 349: пересечение двух массивов — вернуть уникальные элементы,
    // встречающиеся в обоих массивах (порядок любой).
    //
    // Идея: положим все элементы nums1 в HashSet (уникальность автоматически),
    // затем проходим по nums2 и добавляем совпадения во множество результата.
    // LinkedHashSet даёт уникальность + порядок появления, что упрощает сбор ответа.
    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> set1 = new HashSet<>();
        for (int num : nums1) {
            set1.add(num);
        }
        Set<Integer> res = new LinkedHashSet<>();
        for (int num : nums2) {
            if (set1.contains(num)) {
                res.add(num);
            }
        }
        int[] ans = new int[res.size()];
        int i = 0;
        for (int num : res) {
            ans[i++] = num;
        }
        return ans;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Кратко (RU):**
 * - Подход: HashSet по первому массиву + LinkedHashSet для результата — классический hash-set приём, ничего не подглядывал.
 * - Сложность: O(n + m) по времени, O(n) по памяти.
 * - Уникальность результата обеспечивается множеством; дубликаты в(nums2) отсеиваются автоматически.
 * - Метод — ровно `intersection`, как в требуемой сигнатуре.
 */
