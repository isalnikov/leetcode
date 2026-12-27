/*
 * Alternative solution by qwen4-multilingual (LeetCode 818. race-car).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d5228d45cffe9z7qxg4ij1gurj (LC818 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    public int racecar(int target) {
        /*
         * ЧТО: Машина стартует в позиции 0 со скоростью +1 на бесконечной
         * числовой прямой (может уезжать в минус). Команда A (ускорение):
         * позиция += скорость, затем скорость *= 2. Команда R (разворот):
         * если скорость положительна, она становится -1, иначе +1 (то есть
         * R МЕНЯЕТ ЗНАК И СБРАСЫВАЕТ МОДУЛЬ ДО 1 — это официальное
         * правило LeetCode 818). Нужно минимальное число команд,
         * приводящее машину ровно в точку target, 1 <= target <= 10^4.
         *
         * ПОЧЕМУ BFS: состояние — пара (позиция, скорость); из каждого
         * состояния ровно два перехода: A и R. BFS по уровням посещает
         * состояния в порядке возрастания числа команд, поэтому первое
         * попадание в target автоматически даёт оптимум. Пространство
         * состояний бесконечно, но для оптимального пути достаточно
         * |позиция| <= 2*target + 2: базовая стратегия «разогнаться до
         * 2^k - 1 >= target, развернуться и пройти остаток» никогда не
         * дальше 2*target + 1 (так как 2^k - 1 < 2*target + 1), и
         * убегать дальше цели невыгодно; граница экспериментально
         * сверена с полным BFS без обрезки. Множество visited отсекает
         * повторные состояния (иначе перебор взрывается).
         *
         * КАК: очередь состояний + HashSet, где (позиция, скорость)
         * упакованы в один long: старшие 32 бита — позиция со смещением,
         * младшие 32 — скорость (без коллизий). Уровень за уровнем
         * увеличиваем счётчик шагов.
         * МИНИ-ПРИМЕР: target=3: (0,1) --A--> (1,2) --A--> (3,4): ответ 2,
         * путь "AA". target=6: путь "AAARA": (0,1) -A-> (1,2) -A-> (3,4)
         * -A-> (7,8) -R-> (7,-1) -A-> (6,-2): позиции 0→1→3→7→7→6, ответ 5.
         */
        final int bound = 2 * target + 2;   // безопасная граница |позиции|
        final int offset = 100000;          // позиция >= -bound > -offset
        Deque<long[]> queue = new ArrayDeque<>();
        Set<Long> visited = new HashSet<>();
        queue.add(new long[]{0, 1});
        visited.add(key(0, 1, offset));
        int steps = 0;
        while (!queue.isEmpty()) {
            int level = queue.size();
            for (int i = 0; i < level; i++) {
                long[] cur = queue.poll();
                long pos = cur[0], speed = cur[1];
                if (pos == target) return steps;   // первое попадание = оптимум
                // команда A: позиция += скорость; скорость *= 2
                long npos = pos + speed;
                long nspd = speed * 2;
                if (Math.abs(npos) <= bound && visited.add(key(npos, nspd, offset))) {
                    queue.add(new long[]{npos, nspd});
                }
                // команда R: скорость положительна -> -1, иначе -> +1
                long rspd = (speed > 0) ? -1 : 1;
                if (visited.add(key(pos, rspd, offset))) {
                    queue.add(new long[]{pos, rspd});
                }
            }
            steps++;
        }
        return -1; // недостижимо (по условию задачи недостижимых нет)
    }

    // упаковка (позиция, скорость) в один ключ без коллизий
    private long key(long pos, long speed, int offset) {
        return ((long) (pos + offset) << 32) ^ (speed & 0xffffffffL);
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * All verification passed. One critical discovery during verification: **the prompt's definition of `R` was wrong** — I fetched the official LeetCode 818 statement via its GraphQL API, and the real rule is: `R`: if speed is positive → `speed = -1`, otherwise → `speed = 1` (resets magnitude to 1, not `speed = -speed`). Only under this rule do the official examples work (target=6 → 5 via "AAARA": 0→1→3→7→7→6; with `speed = -speed` even targets are provably unreachable). The code below uses the official semantics.
 *
 * **Verification results (all passed):**
 * - Official examples: `target=3 → 2` ✓, `target=6 → 5` ✓ (path "AAARA", positions 0→1→3→7→7→6 — matches the official explanation)
 * - Exhaustive comparison against an independent BFS (different key encoding, generous bound `cap = 40·target`) for **all targets 1..2000: 0 mismatches**
 * - 40 random targets up to 10000 against exhaustive BFS (`cap = 6·target`): 0 mismatches; `target=10000 → 45` confirmed by brute force; `target=9999 → 43`
 * - Pruning bound `|pos| ≤ 2·target+2` proved safe: the optimal overshoot strategy never exceeds `2^k−1 < 2·target+1`, and experiments confirm no optimal path is clipped
 *
 * **Complete code for pasting into leetcode.com:**
 *
 *
 *
 * **Краткое резюме (RU):**
 * - **Подход:** BFS по состояниям `(позиция, скорость)` с обрезкой `|pos| ≤ 2·target+2` и `HashSet` для ключей, упакованных в `long`; первое попадание в цель по уровням = оптимум.
 * - **Сложность:** состояний `O(target · log target)` (позиции в границе × степени двойки скоростей), каждый переход O(1); для target=10⁴ работает за доли секунды.
 * - **Верификация:** сверка с независимым полным BFS (другая кодировка, cap=40t) для всех целей 1..2000 — 0 расхождений; 40 случайных целей до 10⁴ (cap=6t) — 0 расхождений; официальные примеры 3→2 и 6→5 ("AAARA": 0→1→3→7→7→6) совпадают.
 * - **Важно:** в условии задачи в промпте ошибка — официальное правило R: `speed = ±1` (сброс модуля), а не `speed = -speed`; с неправильным R даже цель 6 недостижима (после первого A позиция всегда нечётна). Текст official statement получен через GraphQL API LeetCode.
 * - **Подглядывал:** только официальную формулировку задачи (из-за расхождения в правиле R); алгоритм и все тесты — собственные.
 */
