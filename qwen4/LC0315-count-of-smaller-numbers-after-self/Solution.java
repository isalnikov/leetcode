/*
 * Alternative solution by qwen4-multilingual (LeetCode 315. count-of-smaller-numbers-after-self).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d574f3c4dffeu4mfMGsQZbkalE (LC315 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    // Задача 315: для каждого i найти количество j > i, у которых nums[j] < nums[i].
    // Идея: обход СПРАВА НАЛЕВО + BIT (дерево Фенвика) + сжатие координат.
    // Идём справа, поэтому в BIT уже вставлены все элементы, стоящие ПРАВЕЕ текущего.
    // Значения сжимаем в ранги 1..m (уникальные), ранг x ищем бинарным поиском.
    // ans[i] = query(r-1) — сумма количеств значений строго меньше r, уже вставленных справа;
    // затем update(r, +1) — добавляем текущий элемент.
    // Сложность: O(n log n) по времени, O(n) по памяти.
    public List<Integer> countSmaller(int[] nums) {
        int n = nums.length;
        // Сжатие координат: сортируем копию и убираем дубликаты
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        int m = 0;
        for (int i = 0; i < n; i++) {
            if (i == 0 || sorted[i] != sorted[i - 1]) {
                sorted[m++] = sorted[i];
            }
        }

        int[] bit = new int[m + 1];
        int[] ans = new int[n];

        // Обход справа налево: в BIT только элементы правее текущего
        for (int i = n - 1; i >= 0; i--) {
            int r = rank(sorted, m, nums[i]); // ранг 1-based
            ans[i] = query(bit, r - 1);       // сколько строго меньших уже вставлено
            update(bit, m, r, 1);             // вставляем текущее значение
        }

        List<Integer> res = new ArrayList<>(n);
        for (int x : ans) res.add(x);
        return res;
    }

    // Бинарный поиск первого элемента >= x в sorted[0..m): ранг x (1-based)
    private int rank(int[] sorted, int m, int x) {
        int lo = 0, hi = m;
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (sorted[mid] < x) lo = mid + 1;
            else hi = mid;
        }
        return lo + 1;
    }

    // Сумма на префиксе [1..i]
    private int query(int[] bit, int i) {
        int s = 0;
        while (i > 0) {
            s += bit[i];
            i -= i & -i;
        }
        return s;
    }

    // прибавить v к позиции i
    private void update(int[] bit, int len, int i, int v) {
        while (i <= len) {
            bit[i] += v;
            i += i & -i;
        }
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Подход: классическая связка «сжатие координат + дерево Фенвика» с обходом справа налево — известная техника для этой задачи, без подглядываний.
 * - `ans[i] = query(r-1)` даёт количество строго меньших уже вставленных (то есть стоящих правее) элементов, затем вставляем текущий.
 * - Сложность: O(n log n) время (сортировка + n бинарных поисков/обновлений), O(n) память.
 * - Проверено ментально на [5,2,6,1] → [2,1,1,0], [2,2,2] → [0,0,0] (дубликаты корректны: ранг один и тот же, query(r-1) их не считает), пустой массив → [].
 */
