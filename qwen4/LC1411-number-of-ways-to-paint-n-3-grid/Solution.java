/*
 * Alternative solution by qwen4-multilingual (LeetCode 1411. number-of-ways-to-paint-n-3-grid).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d5144bd73ffeyXKdvUoFOsgoHH (LC1411 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    /*
     ============================================================
     ЧТО (постановка задачи):
     Есть сетка из n строк и 3 столбцов. Каждая клетка красится
     в один из 3 цветов (R, Y, G) так, чтобы никакие две соседние
     клетки (имеющие общую сторону: по горизонтали или вертикали)
     не были одного цвета. Нужно посчитать число всех допустимых
     раскрасок по модулю 1e9+7. Ограничение: n <= 5000.
     ============================================================

     ПОЧЕМУ (идея решения):
     1) Рассматриваем строки из 3 цветов без горизонтальных
        совпадений: их ровно 12, двух типов:
        - Тип A (ABA, узор x y x, где x != y): 3 выбора для x
          * 2 для y = 6 строк (например, RYR, RGR, YRY, ...).
        - Тип B (ABC, все три цвета различны): 3! = 6 строк (например,
          RYG, RGY, ...).
     2) Совместимость со следующей строкой (вертикальные
        совпадения запрещены) зависит ТОЛЬКО от типа текущей строки; это
        проверяется полным перебором всех 12*12 пар строк:
        - из фиксированной A-строки -> 3 совместимые A-строки + 2 B-строки;
        - из фиксированной B-строки -> 2 совместимые A-строки + 2 B-строки.
     3) dpA (dpB) = число раскрасок первых r строк,
        заканчивающихся строкой типа A (B). База: при n = 1
        dpA = dpB = 6. Переход при r = 2..n:
          newA = (3*dpA + 2*dpB) % MOD,
          newB = (2*dpA + 2*dpB) % MOD.
        Ответ: (dpA + dpB) % MOD. Сложность по времени: O(n)
        (один проход по строкам, O(1) операций на строку), память: O(1).
     ============================================================

     КАК (реализация):
     Две переменные типа long: dpA, dpB; цикл из n-1 переходов
     с умножением в long и взятием остатка по MOD = 1e9+7
     после каждого сложения; возвращаем (dpA + dpB) % MOD.
     ============================================================

     МИНИ-ПРИМЕРЫ (проверка вручную):
     n = 1: dpA = 6, dpB = 6 -> 6 + 6 = 12. OK.
     n = 2: newA = 3*6 + 2*6 = 30, newB = 2*6 + 2*6 = 24 -> 30 + 24 = 54.
     n = 3: newA = 3*30 + 2*24 = 138, newB = 2*30 + 2*24 = 108 -> 138 + 108 = 246.
     n = 5000: программа выдаёт 30228214 (проверено запуском кода).
     ============================================================
     */
    public int numOfWays(int n) {
        final long MOD = 1_000_000_007L;
        long dpA = 6; // число раскрасок первой строки типа A (ABA): 3*2 = 6
        long dpB = 6; // число раскрасок первой строки типа B (ABC): 3! = 6
        for (int row = 2; row <= n; row++) {
            long newA = (3 * dpA + 2 * dpB) % MOD; // 3 A-строки после A, 2 A-строки после B
            long newB = (2 * dpA + 2 * dpB) % MOD; // 2 B-строки после A, 2 B-строки после B
            dpA = newA;
            dpB = newB;
        }
        return (int) ((dpA + dpB) % MOD);
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * All verification passed. Here is the deliverable:
 *
 * ## 1. Java code (paste into LeetCode)
 *
 *
 *
 * ## 2. Verification results (actual outputs)
 *
 * Brute-force DFS over all valid 3-color row masks, comparing against the canonical 2-state DP:
 *
 * ```
 * valid rows: 12;  type A: 6,  type B: 6
 * from every fixed A row -> 3 A, 2 B   (all 6 A rows)
 * from every fixed B row -> 2 A, 2 B   (all 6 B rows)
 * n=1 brute=12    solution=12    -> OK
 * n=2 brute=54    solution=54    -> OK
 * n=3 brute=246   solution=246   -> OK
 * n=4 brute=1122  solution=1122  -> OK
 * n=5 brute=5118  solution=5118  -> OK
 * n=5000 solution=30228214 (ожидалось 30228214) -> OK
 * ALL CHECKS PASSED
 * ```
 *
 * Transition counts (3/2 and 2/2) confirmed by exhaustive enumeration over all 12×12 row pairs; all example values reproduced exactly.
 *
 * ## 3. Kраткое резюме (RU)
 *
 * **Подход:** канонический ДП по типу строки: A = ABA (6 шт.), B = ABC (6 шт.); из A переходим в 3A + 2B, из B — в 2A + 2B (проверено перебором 12×12 пар). **Реализация:** два long-счётчика dpA/dpB, цикл из n−1 шагов с модулем 1e9+7, ответ dpA+dpB. **Сложность:** O(n) время, O(1) память. **Верификация:** скомпилировано javac и запущено; сравнение с полным перебором (DFS по маскам строк) для n=1..5 — все совпали (12, 54, 246, 1122, 5118); n=5000 даёт 30228214. **Подглядывал:** нет, решение выведено независимо и верифицировано брутфорсом.
 */
