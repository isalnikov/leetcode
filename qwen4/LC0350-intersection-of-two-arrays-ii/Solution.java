/*
 * Alternative solution by qwen4-multilingual (LeetCode 350. intersection-of-two-arrays-ii).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d56db8ef5ffechPz5gr056B8AT (LC350 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        // Задача 350: пересечение двух массивов с сохранением дубликатов.
        // Идея: посчитать частоты элементов (HashMap<Integer,Integer>),
        // затем «вычитать» совпадения — элемент попадает в ответ
        // min(count1, count2) раз.
        // Счётчики строим по КОРОТКОМУ массиву — так меньше операций с map.
        if (nums1 == null || nums2 == null || nums1.length == 0 || nums2.length == 0) {
            return new int[0];
        }
        int[] shortArr = nums1.length <= nums2.length ? nums1 : nums2;
        int[] longArr = nums1.length <= nums2.length ? nums2 : nums1;

        Map<Integer, Integer> counts = new HashMap<>();
        for (int x : shortArr) {
            counts.merge(x, 1, Integer::sum); // подсчёт частот короткого массива
        }

        List<Integer> result = new ArrayList<>();
        for (int x : longArr) {
            int c = counts.getOrDefault(x, 0);
            if (c > 0) {
                result.add(x);      // берём совпадение
                if (c == 1) {
                    counts.remove(x); // больше элемент не встречается
                } else {
                    counts.put(x, c - 1); // уменьшаем остаток
                }
            }
        }

        int[] ans = new int[result.size()];
        for (int i = 0; i < ans.length; i++) {
            ans[i] = result.get(i);
        }
        // Сложность: O(n + m) время, O(min(n, m)) память.
        return ans;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Классическая техника: хеш-таблица частот + «вычитание» при обходе второго массива.
 * - Строим счётчики по более короткому массиву, затем идём по длинному, добавляя элемент в ответ, пока его счётчик > 0 — дубликаты сохраняются автоматически.
 * - Сложность: O(n + m) время, O(min(n, m)) дополнительная память.
 * - Известный стандартный паттерн (two-pointer не нужен, порядок не важен), без подглядываний.
 */
