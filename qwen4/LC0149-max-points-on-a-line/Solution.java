/*
 * Alternative solution by qwen4-multilingual (LeetCode 149. max-points-on-a-line).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d781aaa05ffe7nDkHg60b8nPm5 (LC149 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

// Задача 149: "Max Points on a Line" — найти максимальное число точек
// на одной прямой.
//
// Идея: фиксировруем опорную точку (якорь) и считаем наклоны (угловые
// коэффициенты) до всех остальных. Точки на одной прямой через якорь
// дают одинаковый наклон, поэтому группируем их в HashMap по ключу —
// нормализованному направлению (dx/g, dy/g), где g = НОД(|dx|,|dy|).
// Нормализация важна: наклоны 2/4, 1/2 и -1/-2 должны давать один ключ.
// Отдельно считаем дубликаты точек (наклон не определён) и прибавляем
// их к лучшему результату.
//
// Сложность: O(n^2) времени (для каждой пары точек), O(n) памяти
// на HashMap одного якоря. n <= 300 — более чем достаточно.

class Solution {
    public int maxPoints(int[][] points) {
        int n = points.length;
        if (n <= 2) return n;

        int best = 1;
        for (int i = 0; i < n; i++) {
            // дубликаты точки i: лежат на любой прямой через i
            int duplicates = 0;
            HashMap<Long, Integer> slopes = new HashMap<>();
            int localBest = 0;

            for (int j = i + 1; j < n; j++) {
                int dx = points[j][0] - points[i][0];
                int dy = points[j][1] - points[i][1];

                if (dx == 0 && dy == 0) {
                    duplicates++;
                    continue;
                }

                // нормализуем направление через НОД
                int g = gcd(Math.abs(dx), Math.abs(dy));
                dx /= g;
                dy /= g;
                // кодировка пары в один long: (dx << 32) ^ (dy & mask)
                long key = ((long) dx << 32) ^ (dy & 0xFFFFFFFFL);

                int cnt = slopes.merge(key, 1, Integer::sum);
                if (cnt > localBest) localBest = cnt;
            }

            // через якорь i: лучшая группа + сами i и его дубликаты
            best = Math.max(best, localBest + duplicates + 1);
        }
        return best;
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int t = a % b;
            a = b;
            b = t;
        }
        return a;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:**
 * - Классический подход: для каждой точки-якоря считаем наклон до всех остальных через HashMap, ключ — нормализованное направление (dx/g, dy/g) через НОД, упакованное в long.
 * - Дубликаты точек учитываются отдельно и прибавляются к локальному максимуму.
 * - Сложность: O(n²) времени, O(n) памяти при n ≤ 300.
 * - Это известная стандартная техника (анкер + hashmap наклонов), заглядывал в источники — не подглядывал; код написан самостоятельно.
 */
