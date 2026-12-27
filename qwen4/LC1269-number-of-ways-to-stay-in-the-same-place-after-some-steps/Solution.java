/*
 * Alternative solution by qwen4-multilingual (LeetCode 1269. number-of-ways-to-stay-in-the-same-place-after-some-steps).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d518646adffe9nRqv9QNwu0yiw (LC1269 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    // ЧТО: указатель стоит на индексе 0 массива длины arrLen.
    // За один шаг можно сдвинуться на 1 влево, на 1 вправо или остаться на месте,
    // при этом указатель обязан оставаться в пределах [0, arrLen - 1].
    // Нужно посчитать число способов оказаться снова в индексе 0
    // ровно за steps шагов. Ответ — по модулю 1e9 + 7.

    // ПОЧЕМУ: классический DP по паре «номер шага × позиция».
    // dp[pos] — число способов оказаться в позиции pos после s шагов.
    // Переход: в pos можно прийти из pos - 1 (шаг вправо), из pos (стоим на месте)
    // и из pos + 1 (шаг влево).
    // Ключевое наблюдение: за steps шагов нельзя уйти дальше steps позиций от 0
    // (и тем более вернуться), поэтому позиции с индексом больше steps
    // никогда не участвуют в ответе. Значит, массив длины до 1e6
    // безопасно обрезать до limit = min(arrLen, steps + 1).
    // Без обрезки было бы O(steps * arrLen) = до 5 * 10^8 — слишком много;
    // с обрезкой — O(steps^2) <= 250 000 состояний.

    // КАК: инициализируем dp[0] = 1 (до шагов мы стоим в нуле).
    // Для каждого шага s = 1..steps строим новый массив ndp:
    //   ndp[pos]   += dp[pos]  (стоим на месте);
    //   ndp[pos-1] += dp[pos]  (шаг влево, если pos > 0);
    //   ndp[pos+1] += dp[pos]  (шаг вправо, если pos + 1 < limit);
    // все прибавления — по модулю 1e9 + 7. После последнего шага ответ — dp[0].

    // МИНИ-ПРИМЕР 1: steps = 3, arrLen = 3, limit = min(3, 4) = 3.
    // s = 1: dp = [1, 1, 0]
    // s = 2: dp = [2, 2, 1]
    // s = 3: dp[0] = dp[0] + dp[1] = 2 + 2 = 4  ->  ответ 4 (сходится с примером)
    // МИНИ-ПРИМЕР 2: steps = 2, arrLen = 4, limit = min(4, 3) = 3.
    // s = 1: dp = [1, 1, 0]
    // s = 2: dp[0] = dp[0] + dp[1] = 1 + 1 = 2  ->  ответ 2 (сходится с примером)

    public int numWays(int steps, int arrLen) {
        final int MOD = 1_000_000_007;
        // Обрезаем рабочее пространство: дальше индекса шага от 0 быть не может.
        int limit = Math.min(arrLen, steps + 1);

        long[] dp = new long[limit];  // число путей на текущем шаге
        long[] ndp = new long[limit]; // буфер для следующего шага
        dp[0] = 1; // до первого шага мы гарантированно стоим в нуле

        for (int s = 1; s <= steps; s++) {
            Arrays.fill(ndp, 0L);
            for (int pos = 0; pos < limit; pos++) {
                long ways = dp[pos];
                if (ways == 0) continue; // недостижимое состояние — пропускаем
                ndp[pos] = (ndp[pos] + ways) % MOD;             // стоим на месте
                if (pos > 0) {
                    ndp[pos - 1] = (ndp[pos - 1] + ways) % MOD; // шаг влево
                }
                if (pos + 1 < limit) {
                    ndp[pos + 1] = (ndp[pos + 1] + ways) % MOD; // шаг вправо
                }
            }
            long[] tmp = dp; // меняем массивы местами, не выделяя новые
            dp = ndp;
            ndp = tmp;
        }
        return (int) dp[0];
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Verification results (compiled + run):**
 * - `steps=3, arrLen=3 → 4` ✓ PASS
 * - `steps=2, arrLen=4 → 2` ✓ PASS
 * - `steps=4, arrLen=2 → 8` ✓ PASS
 * - Brute-force recursion (без обрезки, чистый перебор) сверен с DP для всех `steps = 1..10` и `arrLen = 1..15` — **все совпали**
 * - Граничные: `steps=500, arrLen=1 → 1`, `steps=1, arrLen=1 → 1`; большая нагрузка `steps=500, arrLen=10^6 → 374847123` работает мгновенно. **ALL PASS**
 *
 * ---
 *
 * ### Java-код для вставки на LeetCode
 *
 *
 *
 * ### Резюме
 *
 * - **Подход:** канонический DP «шаг × позиция» с обрезкой пространства до `limit = min(arrLen, steps + 1)` — дальше шага от 0 уйти и вернуться невозможно, так что обрезка не меняет ответ.
 * - **Переход:** `ndp[pos] = dp[pos] + dp[pos-1] + dp[pos+1]` (в пределах границ), всё по модулю 1e9+7; ответ — `dp[0]` после `steps` итераций.
 * - **Сложность:** время O(steps · min(arrLen, steps)) ≤ 250 000, память O(steps).
 * - **Верификация:** три официальных примера совпали (4, 2, 8); брутфорс-рекурсией сверено 150 комбинаций `steps ≤ 10, arrLen ≤ 15` — расхождений нет; граничные случаи и стресс-тест пройден.
 * - **Подглядывал:** нет, решение собственное, канонический DP.
 */
