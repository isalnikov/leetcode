/*
 * Alternative solution by qwen4-multilingual (LeetCode 354. russian-doll-envelopes).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d56d86d1effePRiE7CH7OFxzQy (LC354 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    // LeetCode 354 — «Конверты-матрёшки»
    //Envelope A[w1,h1] влезает в B[w2,h2], только если w1 < w2 И h1 < h2 (строго).
    //Нужно:max-кол-во вкладываемых конвертов.
    //
    //Идея: отсортируем по ширине по возрастанию; при ОДИНАКОВЫХ ширинах —
    //по высоте по УБЫВАНИЮ. Тогда в одинаковых шинах высоты не возрастают,
    //и строгий LIS (LIS) по высотам никогда не выберет два конверта
    //с одинаковой шириной (иначе нарушилось бы строгое w).
    //Остаётся классическая задача: строго возрастающая
    //подпоследовательность (LIS) длин n log n — метод «терминалов» +
    //двоичный поиск (lower_bound): tails[i] — наименьшая возможная
    //«хвостовая» высота растущей подпоследовательности длины i+1.
    //
    //Сложность: сортировка O(n log n), LIS O(n log n) → итого O(n log n),
    //память O(n).
    public int maxEnvelopes(int[][] envelopes) {
        int n = envelopes.length;

        //Ширина — по возрастанию; при равных ширинах — высота по убыванию
        //(это КРИТИЧНО: не даёт двум конвертам одной ширины
        //попасть в одну возрастающую последовательность).
        Arrays.sort(envelopes, (a, b) -> a[0] == b[0] ? b[1] - a[1] : a[0] - b[0]);

        //Строгий LIS по высотам (lower_bound: первый индекс, где tails[idx] >= h).
        int[] tails = new int[n];
        int size = 0;
        for (int[] env : envelopes) {
            int h = env[1];
            //Бинарный поиск первой позиции с tails[idx] >= h.
            int lo = 0, hi = size;
            while (lo < hi) {
                int mid = (lo + hi) >>> 1;
                if (tails[mid] < h) lo = mid + 1;
                else hi = mid;
            }
            tails[lo] = h;
            size = Math.max(size, lo + 1);
        }
        return size;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Кратко (RU):**
 * - Подход: сортировка (ширина ↑, при равных — высота ↓) + строгий LIS по высотам за O(n log n) через метод «терминалов» с бинарным поиском (lower_bound).
 * - Убывающая высота при равных ширинах — ключевой трюк, исключающий два конверта одной ширины в одной цепочке.
 * - Использована известная техника (LIS + сортировка, как в 300 Longest Increasing Subsequence), без подглядываний.
 * - Итоговая сложность: время O(n log n), память O(n).
 */
