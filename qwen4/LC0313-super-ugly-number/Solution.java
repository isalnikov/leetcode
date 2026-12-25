/*
 * Alternative solution by qwen4-multilingual (LeetCode 313. super-ugly-number).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d57558903ffeG7E0xJHd2m6ASL (LC313 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 313: n-е «супер-уродливое» число — положительное целое,
    // все простые множители которого входят в данный отсортированный список primes.
    // 1-е супер-уродливое число — 1.
    public int nthSuperUglyNumber(int n, int[] primes) {
        // Идея (k-указатели, обобщение «Уродливых чисел II»):
        // каждый список primes[j] «порождает» свою арифметическую прогрессию
        // ugly[idx[j]] * primes[j]. На каждом шаге берём минимум среди k кандидатов
        // и продвигаем ВСЕ указатели, чей кандидат равен этому минимуму
        // (иначе дубликаты). long — чтобы не переполниться при n до 1e5.
        int k = primes.length;
        long[] ugly = new long[n];
        ugly[0] = 1;
        int[] idx = new int[k];
        long[] cand = new long[k];
        for (int j = 0; j < k; j++) {
            cand[j] = ugly[0] * primes[j]; // кандидаты = 1 * primes[j]
        }
        for (int i = 1; i < n; i++) {
            long next = Long.MAX_VALUE;
            for (int j = 0; j < k; j++) {
                next = Math.min(next, cand[j]);
            }
            ugly[i] = next;
            for (int j = 0; j < k; j++) {
                if (cand[j] == next) { // продвигаем все совпадающие указатели
                    idx[j]++;
                    cand[j] = ugly[idx[j]] * primes[j];
                }
            }
        }
        // Сложность: O(n*k) время, O(n+k) память.
        return (int) ugly[n - 1];
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Подход: классический k-указательный метод для ugliy-чисел — k «прогрессий» ugly[idx[j]] * primes[j], на каждом шаге выбираем минимум и продвигаем все указатели с этим минимумом.
 * Сложность: O(n·k) по времени (до ~10⁷ операций — проходит), O(n+k) по памяти.
 * Использована известная техника (обобщение Ugly Number II), без подглядываний; типа `long` для защиты от переполнения.
 */
