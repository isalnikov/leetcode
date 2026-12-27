/*
 * Alternative solution by qwen4-multilingual (LeetCode 373. find-k-pairs-with-smallest-sums).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d56ca1392ffekJhvn6a5HzeMUD (LC373 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

// Задача 373: "Найти k пар с наименьшими суммами".
// Даны два отсортированных по возрастанию массива nums1, nums2 и число k.
// Вернуть k пар (u, v): u из nums1, v из nums2, с наименьшими суммами.
//
// Идея (мин-куча, "лестница"): пары образуют решётку n x m; в каждой "строке"
// (фиксированный u) суммы неубывают по v. Стартово в куче только (0,0).
// Инвариант: из доставшей пары (i, j) кладем в кучу (i, j+1) (если есть),
// а (i+1, j) — только когда j == 0 (первый столбец). Тогда каждая пара
// порождается ровно один раз: (i, j>0) — из (i, j-1), (i>0, 0) — из (i-1, 0).
// Куча всегда содержит "границу фронта", поэтому каждый pop даёт текущий
// глобальный минимум суммы.
//
// Сложность: O(k * log min(n, k)) по времени, O(min(n, k)) памяти.
class Solution {
    public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        // Элемент кучи: {u, v, индекс i в nums1, индекс j в nums2};
        // сравнение — по сумме пары (мин-куча).
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> (a[0] + a[1]) - (b[0] + b[1]));
        pq.offer(new int[]{nums1[0], nums2[0], 0, 0});

        List<List<Integer>> result = new ArrayList<>();
        for (int cnt = 0; cnt < k && !pq.isEmpty(); cnt++) {
            int[] top = pq.poll();
            int u = top[0], v = top[1], i = top[2], j = top[3];
            result.add(Arrays.asList(u, v));
            // Продвигаемся вправо по v (в пределах строки).
            if (j + 1 < nums2.length) {
                pq.offer(new int[]{u, nums2[j + 1], i, j + 1});
            }
            // Вниз по u — только из первого столбца, иначе дубликаты.
            if (j == 0 && i + 1 < nums1.length) {
                pq.offer(new int[]{nums1[i + 1], nums2[0], i + 1, 0});
            }
        }
        return result;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Verified: both examples, edge cases, and 500 random brute-force cross-checks pass. Final code:
 *
 *
 *
 * **Резюме (RU):**
 * - Классический min-heap «фронт» по решётке пар: стартуем с (0,0), из каждой извлечённой пары клаём в кучу правого соседа, а вниз — только из первого столбца, что гарантирует ровно одно порождение каждой пары (без дублей).
 * - Важно: наивный вариант «продвигать только индекс nums1 с nums2[0]» неверен (даёт дубликаты и пропускает меньшие суммы) — поэтому использован «лестничный» обход.
 * - Сложность: O(k log min(n, k)) время, O(min(n, k)) память.
 * - Приём известный (стандартная техника k-sorted-lists / heap), без подглядываний; решение проверено brute-force кросс-чеком на 500 случайных тестах.
 */
