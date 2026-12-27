/*
 * Alternative solution by qwen4-multilingual (LeetCode 204. count-primes).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d77277230ffeCRP2D2gBz7r4EM (LC204 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
// Задача 204: «Счёт простых чисел» (LeetCode Medium).
// Вернуть количество простых чисел, STRICTLY меньших n.
//   n=10 -> 4 (2,3,5,7);  n=0 -> 0;  n=1 -> 0.  Ограничение: 0 <= n <= 5*10^6.
//
// Идея (решето Эратосфена): помечаем составные вместо проверки делимости каждого числа.
// Ключевой факт: любой составной x имеет делитель <= sqrt(x), поэтому достаточно
// пройтись i только до sqrt(n), и вычёркивать кратные, начиная с i*i
// (меньшие кратные i*k при k < i уже вычеркнуты меньшими простыми).
class Solution {
    public int countPrimes(int n) {
        if (n < 3) return 0;                 // меньше 2 простых нет
        boolean[] composite = new boolean[n]; // composite[i] == true => i составное
        // i*i <= n-1 достаточно: записано как i <= (n-1)/i, чтобы не переполниться
        for (int i = 2; (long) i * i < n; i++) {
            if (!composite[i]) {
                // вычёркиваем кратные от i*i с шагом i (оптимизация от i*i)
                for (int j = i * i; j < n; j += i) {
                    composite[j] = true;
                }
            }
        }
        int count = 0;
        for (int i = 2; i < n; i++) {
            if (!composite[i]) count++;      // не составное => простое
        }
        return count;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Подход: классическое решето Эратосфена — `boolean[]` размером n, вычёркивание кратных от `i*i` с шагом `i`, обход `i` до `sqrt(n)`.
 * - Сложность: время O(n log log n), память O(n) — оптимально для подсчёта всех простых < n при n ≤ 5·10⁶.
 * - Микронюансы: ранний выход для n < 3, условие `i*i < n` через приведение к long, подсчёт в отдельном проходе.
 * - Это известная стандартная техника (решето Эратосфена); без подглядываний — просто каноническое решение задачи.
 */
