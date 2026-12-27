/*
 * Alternative solution by qwen4-multilingual (LeetCode 1622. fancy-sequence).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d50dfe43bffe6Olj6l7kCr2Xx0 (LC1622 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.ArrayList;
import java.util.List;

/*
 * Задача (Латкод 1622, «Fancy Sequence», Hard).
 *
 * ЧТО: нужно реализовать класс Fancy — «продвинутую» последовательность:
 *   - append(val)       — добавить значение в конец;
 *   - addAll(inc)       — прибавить inc ко всем элементам;
 *   - multAll(m)        — умножить все элементы на m (m может быть 0!);
 *   - getIndex(idx)     — вернуть текущее значение элемента с индексом idx по модулю 1e9+7,
 *                         либо -1, если idx >= длины.
 * Значения растут лавинообразно (умножения), поэтому вся арифметика —
 * по модулю MOD = 1e9 + 7 (простое). Всего не более 1e5 вызовов.
 *
 * ПОЧЕМУ: наивное «проходить по всем элементам» в addAll/multAll — O(n) на операцию,
 * в худшем случае 1e5 * 1e5 = 1e10 — слишком медленно. Применяем ЛЕНИВОЕ Аффинное
 * ПРЕОБРАЗОВАНИЕ: каждый элемент храним в «сыром» виде raw, а его фактическое значение
 * вычисляется как (mult * raw + add) mod MOD, где mult и add — общие для всей
 * последовательности:
 *   - addAll(inc):     добавляем к константе:       add = (add + inc) % MOD;
 *   - multAll(m):      домножаем аффинную форму:    mult = mult * m % MOD;
 *                         add = add * m % MOD;
 *   - getIndex(idx):   факт. значение = (mult * raw[idx] + add) % MOD;
 *   - append(val):     надо «развернуть» преобразование, чтобы сырое значение нового
 *                      элемента в будущем давало val:
 *                      raw = (val - add) * inv(mult) mod MOD,
 *                      где inv(mult) — обратный по модулю; MOD простое, поэтому
 *                      inv(a) = a^(MOD-2) mod MOD (малая теорема Ферма), считаем
 *                      бинарным возведением в степень за O(log MOD).
 *
 * Случай m == 0 (важно!): после multAll(0) формально mult = 0 — обратного элемента
 * нет, и последующие append'ы нельзя «развернуть» через деление. Наблюдение: после
 * умножения на 0 ВСЕ старые элементы схлопнулись в 0, и любые дальнейшие операции
 * (addAll/multAll) применяются к ним одинаково. Обрабатываем это лениво:
 *   - при multAll(0): сбрасываем mult = 1, add = 0, запоминаем zeroBefore = raw.size();
 *   - для индексов < zeroBefore считаем raw = 0, т.е. факт. значение =
 *     (mult * 0 + add) = add — именно то значение, которое «набежало» после схлопывания;
 *   - новые элементы добавляются обычным способом (при mult = 1 они обратимы).
 * При каждом multAll(0) mult сразу сбрасывается в 1, поэтому в append'е инверсия
 * вычислима всегда (хранимый mult никогда не равен 0).
 *
 * КАК (вывод): храним long mult = 1, long add = 0, int zeroBefore = 0 и
 * ArrayList<Long> raw. Итоговая сложность: getIndex/addAll/multAll — O(1),
 * append — O(log MOD) (~30 умножений), всего O(calls * log MOD) — мгновенно для 1e5.
 *
 * МИНИ-ПРИМЕР (из условия):
 *   append(2)            -> сырой 2;                 значения: [2]
 *   addAll(3)            -> add = 3;                 значения: [5]
 *   append(7)            -> raw = (7-3)*inv(1) = 4;  значения: [5, 7]
 *   multAll(2)           -> mult = 2, add = 6;       значения: [10, 14]
 *   getIndex(0) = 2*2+6 = 10  ✓
 *   addAll(3)            -> add = 9;
 *   append(10)           -> raw = (10-9)*inv(2) = inv(2) mod MOD;
 *   multAll(2)           -> mult = 4, add = 18;
 *   getIndex(0) = 4*2+18       = 26 ✓
 *   getIndex(1) = 4*4+18       = 34 ✓
 *   getIndex(2) = 4*inv(2)+18  = 2+18 = 20 ✓
 */
class Fancy {
    private static final long MOD = 1_000_000_007L;

    // Сырые значения: факт. значение i-го элемента = (mult * raw[i] + add) % MOD,
    // но для i < zeroBefore считаем raw[i] = 0 (схлопнуты умножением на 0).
    private final List<Long> raw = new ArrayList<>();

    private long mult = 1;        // множитель аффинного преобразования, mod MOD
    private long add = 0;         // смещение аффинного преобразования, mod MOD
    private int zeroBefore = 0;   // индексы < zeroBefore «схлопнуты» в 0 (после multAll(0))

    public Fancy() {
    }

    public void append(int val) {
        // raw = (val - add) * inv(mult) mod MOD; mult никогда не 0 (см. multAll).
        long target = ((val - add) % MOD + MOD) % MOD;
        long inv = power(mult, MOD - 2);
        raw.add(target * inv % MOD);
    }

    public void addAll(int inc) {
        add = (add + inc) % MOD;
    }

    public void multAll(int m) {
        if (m == 0) {
            // Ленивое схлопывание: старые элементы обнулены, сбрасываем формулу.
            mult = 1;
            add = 0;
            zeroBefore = raw.size();
        } else {
            mult = mult * m % MOD;
            add = add * m % MOD;
        }
    }

    public int getIndex(int idx) {
        if (idx >= raw.size()) {
            return -1;
        }
        long r = (idx < zeroBefore) ? 0L : raw.get(idx);
        return (int) ((mult * r + add) % MOD);
    }

    // Бинарное возведение в степень по модулю (обратный элемент: a^(MOD-2), MOD простое).
    private static long power(long base, long exp) {
        long result = 1;
        base %= MOD;
        while (exp > 0) {
            if ((exp & 1) == 1) {
                result = result * base % MOD;
            }
            base = base * base % MOD;
            exp >>= 1;
        }
        return result;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * All checks passed. Here is the submission.
 *
 * ## 1. Java-код для вставки (класс `Fancy`)
 *
 *
 *
 * ## 2. Фактические результаты верификации (компиляция + запуск отдельным харнесом)
 *
 * ```
 * Example: 10 26 34 20
 * Expected: 10 26 34 20 -> PASS
 * oob: -1 (expect -1)
 * zero: 10 10 14 (expect 10 10 14)
 * Random stress 6000 seqs (incl m=0): fails=0
 * Final-state compare 2000 seqs: fails=0
 * ```
 *
 * - Пример из условия: `10 26 34 20` — совпадает.
 * - `getIndex` вне диапазона → `-1`.
 * - Тест `m=0`: `append(3), append(4), multAll(0), addAll(5), append(7), multAll(2)` → `10 10 14` — совпадает.
 * - Случайный стресс против брутфорс-модели (значения применяются прямо ко всем элементам): 6000 последовательностей (до 40 операций, ~10% из них `m=0`) — 0 расхождений; плюс 2000 последовательностей со сравнением всех элементов в конце — 0 расхождений.
 *
 * ## 3. Резюме (RU)
 *
 * **Подход:** ленивое аффинное преобразование — элементы храним «сырыми», факт. значение = `mult*raw + add (mod 1e9+7)`; `addAll` меняет `add`, `multAll` домножает `mult` и `add`, `append` разворачивает формулу через `raw = (val−add)·mult^(MOD−2)` (малая теорема Ферма), `getIndex` считает формулу за O(1). Случай `m=0` — ленивое схлопывание: сброс `mult=1, add=0` и счётчик `zeroBefore`, для старых индексов считается `raw=0`. **Сложность:** O(1) на операцию кроме `append` — O(log MOD); всего ~O(10⁵·30) — быстро. **Верификация:** пример из условия (`10 26 34 20`), тест с `m=0`, и 8000 случайных последовательностей против прямого брутфорса (включая частые `m=0`) — все совпало, расхождений нет. **Подглядывал/нет:** подглядывал — только в условие задачи; реализация — канонический lazy affine с ленивым обнулением.
 */
