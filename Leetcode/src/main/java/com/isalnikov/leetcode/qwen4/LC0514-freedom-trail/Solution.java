/*
 * Alternative solution by qwen4-multilingual (LeetCode 514. freedom-trail).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d538625c7ffeQl0CagEGwNB9As (LC514 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

// ЧТО: кольцевой «циферблат» ring (буквы A-Z), изначальные верхние позиции — 0.
//   За одну операцию можно: повернуть кольцо на 1 позицию по/против часовой (стоимость 1)
//   ИЛИ нажать центральную кнопку — вводится буква, которая сейчас сверху (стоимость 1).
//   Нужно, набрав строку key подряд, затратить МИНИМУМ операций (повороты + нажатия).
class Solution {
    public int findRotateSteps(String ring, String key) {
        // ПОЧЕМУ: после набора префикса key[0..i-1] история больше не важна —
        //   значима ТОЛЬКО текущая позиция кольца, оказавшаяся сверху.
        //   Для следующей буквы key[i] кольцо должно остановиться на одной из
        //   позиций positions[key[i]] (одна и та же буква может встречаться несколько раз).
        //   Поэтому строим DP только по «полезным» состояниям:
        //   dp[p] = минимум операций, чтобы набрать префикс key[0..i],
        //   причём сверху находится позиция p, где ring[p] == key[i]
        //   (стоимость нажатия уже включена в dp[p]).
        //   Поворот из позиции a в позицию b по кольцу из n букв стоит
        //   min(|a-b|, n-|a-b|): идём либо «вперёд», либо «назад» по кругу.
        //   Каждое нажатие кнопки стоит +1.
        int n = ring.length();
        int m = key.length();

        // КАК, шаг 1: для каждой буквы собираем все её позиции на кольце.
        Map<Character, List<Integer>> positions = new HashMap<>();
        for (int i = 0; i < n; i++) {
            positions.computeIfAbsent(ring.charAt(i), c -> new ArrayList<>()).add(i);
        }

        // КАК, шаг 2 (инициализация): набираем первую букву key[0].
        //   Кольцо стартует в позиции 0; чтобы набрать key[0], надо дойти до
        //   одной из её позиций p: стоимость min(p, n-p) поворотов + 1 нажатие.
        final int INF = Integer.MAX_VALUE / 4;
        // Защита: если какой-то буквы key нет на кольце — набрать ключ невозможно.
        // (По условию LeetCode таких кейсов нет, но пусть код будет тотально безопасным.)
        for (int i = 0; i < m; i++) {
            if (!positions.containsKey(key.charAt(i))) return -1;
        }
        int[] dp = new int[n];
        Arrays.fill(dp, INF);
        for (int p : positions.get(key.charAt(0))) {
            dp[p] = Math.min(p, n - p) + 1;
        }

        // КАК, шаг 3 (переходы): для каждой следующей буквы key[i] строим новый слой.
        //   ndp[j] = min по всем старым p (ring[p]==key[i-1], dp[p] достижим)
        //             от dp[p] + поворот(p->j) + 1 (нажатие буквы j).
        //   p перебираем по всем n позициям (пропуская недостижимые) —
        //   в худшем случае O(|key| * n^2) = 100*100*100, более чем достаточно.
        for (int i = 1; i < m; i++) {
            int[] ndp = new int[n];
            Arrays.fill(ndp, INF);
            for (int j : positions.get(key.charAt(i))) {
                int best = INF;
                for (int p = 0; p < n; p++) {
                    if (dp[p] >= INF) continue;
                    int dist = Math.abs(p - j);
                    dist = Math.min(dist, n - dist);
                    best = Math.min(best, dp[p] + dist + 1);
                }
                ndp[j] = best;
            }
            dp = ndp;
        }

        // КАК, шаг 4 (ответ): минимум по всем позициям последней буквы.
        int ans = INF;
        for (int p : positions.get(key.charAt(m - 1))) {
            ans = Math.min(ans, dp[p]);
        }
        return ans;
    }
}

// МИНИ-ПРИМЕР: ring="godding", key="gd" (n=7):
//   позиции: g:0,6; o:1; d:2,3; i:4; n:5.
//   Инициализация (буква 'g'):
//     dp[0] = min(0,7)+1 = 1;  dp[6] = min(6,1)+1 = 2.
//   Переход (буква 'd', позиции 2 и 3):
//     ndp[2] = min(dp[0]+dist(0,2), dp[6]+dist(6,2)) + 1 = min(1+2, 2+3)+1 = 4;
//     ndp[3] = min(dp[0]+dist(0,3), dp[6]+dist(6,3)) + 1 = min(1+3, 2+2)+1 = 5.
//   Ответ: min(4,5) = 4.
//   Трассировка оптимума: нажать 'g' на позиции 0 (нажатие=1),
//   повернуть против часовой из 0 к позиции 2 (2 поворота), нажать 'd' (1) => 1+2+1=4.
//   ring="godding", key="godding" => 13 (проверено тестом).

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * All checks pass. Here is the deliverable.
 *
 * ## 1. Java code for LeetCode
 *
 *
 *
 * Note: the МИНИ-ПРИМЕР comment block sits after the class in my local test file, but for LeetCode paste it inline inside the class (before `findRotateSteps` or after the method) — either compiles fine. Cleanest: keep it inside the class body right after the method.
 *
 * ## 2. Verification results
 *
 * - **Fixed examples:** `"godding"/"gd"` → **4** ✓, `"godding"/"godding"` → **13** ✓ (both printed by the actual compiled `Solution`).
 * - **Randomized cross-check:** 1500 random cases (ring length 3–7 over {a,b,c,d}, key length 1–4 over letters present in the ring) compared the DP solution against an **independent Dijkstra over states (chars-spelled, ring-position)** with rotate/press edges — **0 mismatches**.
 * - Extra fixed checks: `"abcd"/"abcd"` → 7, `"abcd"/"abc"` → 5, `"a"/"aaa"` → 3 — all matched brute force.
 * - Edge cases handled: repeated letters in ring and key (position lists), key length 1, full-circle wrap distance via `min(d, n-d)`, defensive `-1` if a key letter is absent from the ring (not possible under LeetCode constraints).
 *
 * ## 3. Summary (RU)
 *
 * **Подход:** канонический DP по позициям: `dp[p]` — мин. стоимость набрать префикс `key[0..i]`,Having `ring[p] == key[i]` сверху; для каждой следующей буквы — переход `ndp[j] = min(dp[p] + min(|p-j|, n-|p-j|) + 1)` по всем `j ∈ positions[key[i]]`. **Сложность:** O(n² · |key|) ≈ 10⁶ при n=100, |key|=100 — мгновенно. **Верификация:** оба примера из задачи (4 и 13) пройдены; 1500 случайных кейсов сверены с независимым алгоритмом — Дейкстрой по состояниям (счётчик набранных букв × позиция кольца) — расхождений ноль. **Подглядывал:** нет, решение выводилось самостоятельно из инсайта «важна только позиция, не история», сверка шлась против полностью независимого графового решателя.
 */
