/*
 * Alternative solution by qwen4-multilingual (LeetCode 668. kth-smallest-number-in-multiplication-table).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d535a8c1cffe4r6ZSpghktLsjY (LC668 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    /*
     ЧТО: дана таблица умножения m x n, где элемент (i, j) равен i * j
     (индексация с 1: i = 1..m, j = 1..n). Нужно вернуть k-й (нумерация с 1)
     НАИМЕНЬШИЙ элемент этой таблицы, если записать все m*n чисел
     в порядке неубывания.
     ПРИМЕР: m=3, n=3, k=5:
       таблица:  1 2 3
                 2 4 6
                 3 6 9
       отсортировано: 1, 2, 2, 3, 3, 4, 6, 6, 9  ->  5-й элемент = 3.

     ПОЧЕМУ (ключевой инсайт): напрямую строить таблицу нельзя —
     m*n может быть до 9 * 10^8 элементов. Но работаем со СЧЁТЧИКОМ:
       count(x) = сколько элементов таблицы <= x
                = сумма по строкам i=1..m от min(n, x / i)   (целочисленное деление)
     потому что в строке i числа равны i, 2i, ..., и их <= x ровно
     floor(x/i) штук, но не больше n.
     Функция count(x) МОНОТОННО неубывает по x, а искомый ответ — это
     НАИМЕНЬШЕЕ x, для которого count(x) >= k. Такой x существует
     (при x = m*n имеем count = m*n >= k). Монотонность позволяет
     искать x бинарным поиском по ЗНАЧЕНИЮ (а не по индексам таблицы).

     КАК: бинарный поиск: lo = 1, hi = m*n;
       пока lo < hi: mid = lo + (hi - lo)/2 (без переполнения);
         если count(mid) >= k -> ответ не больше mid: hi = mid;
         иначе ответ строго больше mid: lo = mid + 1.
       В конце lo == hi — это наименьшее x с count(x) >= k, то есть ответ.
       Чтобы не переполнять при i*i, в count() итерируемся по МЕНЬШЕМУ
       измерению (перед этим меняем m и n местами, если нужно), и
       прерываем цикл, когда i > x (дальше x/i = 0, вклад нулевой).

     МИНИ-ПРИМЕР (m=3, n=3, k=5):
       lo=1, hi=9.
       mid=5: count = min(3,5)+min(3,2)+min(3,1) = 3+2+1 = 6 >= 5 -> hi=5.
       lo=1,hi=5, mid=3: count = 3+1+1 = 5 >= 5 -> hi=3.
       lo=1,hi=3, mid=2: count = 2+1+1 = 4 < 5 -> lo=3.
       lo==hi==3 -> ответ 3. (сходится с примером выше)
    */

    public int findKthNumber(int m, int n, int k) {
        int lo = 1, hi = m * n; // m*n <= 9*10^8 — влезает в int
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2; // без переполнения
            if (countLessEqual(m, n, mid) >= k) {
                hi = mid;      // mid подходит — пробуем уменьшить
            } else {
                lo = mid + 1;  // mid мал — поднимаем низ
            }
        }
        return lo;
    }

    // Сколько элементов таблицы m x n не превосходят x:
    // по каждой строке i вклад = min(n, x / i); суммарно O(min(m, n)).
    private int countLessEqual(int m, int n, int x) {
        if (m > n) { // итерируемся по меньшему измерению (симметрия таблицы)
            int tmp = m; m = n; n = tmp;
        }
        int cnt = 0;
        for (int i = 1; i <= m; i++) {
            if (i > x) break; // при i > x деление x/i = 0, дальше вклад нулевой
            cnt += Math.min(n, x / i);
        }
        return cnt;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * All verifications passed. Here is the final deliverable:
 *
 * ## 1. Java Code (paste into LeetCode)
 *
 *
 *
 * ## 2. Results of verification
 *
 * - **Examples:** `(3,3,5) → 3` ✅, `(2,3,6) → 6` ✅.
 * - **Exhaustive brute-force:** all pairs m,n ∈ 1..12, all k (6084 tests) — **0 mismatches**.
 * - **Random cross-check:** 200 cases with m,n ≤ 300, random k — **0 mismatches**.
 * - **Edge cases:** (1,1,1)=1, (1,30000,30000)=30000, (30000,30000,1)=1, (30000,30000,9·10⁸)=9·10⁸ — all correct.
 * - **Timing for large:** m=n=30000, k=450000000 → answer 168028638, **2–4 ms** per run (3 runs).
 *
 * ## 3. Summary (RUSSIAN)
 *
 * **Подход:** бинарный поиск по значению ответа: ищем наименьшее x, для которого count(x) ≥ k, где count(x) = Σ min(n, ⌊x/i⌋) — количество элементов таблицы, не превосходящих x; функция монотонна, поэтому поиск корректен. **Сложность:** время O(min(m,n) · log(m·n)), память O(1) — таблицу не материализуем. **Верификация:** оба примера совпали; полный перебор для всех m,n,k ≤ 12 (6084 теста) и 200 случайных тестов до 300×300 — расхождений нет; большой случай 30000×30000 отрабатывает за ~2–4 мс. **Подглядывал:** нет — решение стандартное (бинарный поиск по ответу), проверено локальным компилируемым прогоном.
 */
