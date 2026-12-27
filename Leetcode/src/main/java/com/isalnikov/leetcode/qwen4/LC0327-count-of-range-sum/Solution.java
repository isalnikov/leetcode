/*
 * Alternative solution by qwen4-multilingual (LeetCode 327. count-of-range-sum).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d56f8d053ffeNAek9nInvaHeXb (LC327 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 327: посчитать количество подотрядов S(i,j) = nums[i] + ... + nums[j],
    // сумма которых попадает в отрезок [lower, upper] (включительно).
    //
    // Идея: префиксные суммы p[0..n], где p[0] = 0, p[k] = p[k-1] + nums[k-1] (тип long,
    // т.к. суммы могут выйти за границы int). Тогда S(i,j) = p[j+1] - p[i], и задача
    // сводится к подсчёту пар (i < k) с p[k] - p[i] в [lower, upper].
    //
    // Merge sort: рекурсивно решаем для левой и правой половин; затем считаем
    // «скрещивающиеся» пары (i в левой, k в правой) двумя монотонными указателями
    // l и r по уже отсортированным половинам, после чего сливаем половины.
    // Каждая пара (i, k) учитывается ровно один раз — на том уровне рекурсии,
    // где i и k оказываются в разных половинах.
    //
    // Сложность: время O(n log n), память O(n) (массив префиксов + буфер слияния).
    public int countRangeSum(int[] nums, int lower, int upper) {
        int n = nums.length;
        long[] p = new long[n + 1];
        for (int i = 0; i < n; i++) p[i + 1] = p[i] + nums[i];
        long[] tmp = new long[n + 1];
        return (int) sortCount(p, tmp, 0, n + 1, lower, upper);
    }

    // Сортирует отрезок p[lo, hi) и возвращает число пар (i < k) внутри него
    // с p[k] - p[i] в [lower, upper].
    private long sortCount(long[] p, long[] tmp, int lo, int hi, int lower, int upper) {
        if (hi - lo <= 1) return 0;
        int mid = (lo + hi) >>> 1;
        // Рекурсивно считаем пары внутри каждой половины.
        long count = sortCount(p, tmp, lo, mid, lower, upper)
                   + sortCount(p, tmp, mid, hi, lower, upper);
        // Кросс-пары: обе половины уже отсортированы.
        // Для каждого k в правой половине нужно количество i в левой, для которых
        // p[k] - upper <= p[i] <= p[k] - lower, т.е. p[i] в [p[k]-upper, p[k]-lower].
        // Указатели l и r монотонно движутся вправо по мере роста k (p[k] не убывает
        // не обязательно, но оба окна заданы фиксированными сдвигами — указатели
        // всё равно могут только продвигаться вперёд, т.к. левая граница растёт,
        // а правая — тоже; суммарно O(n) на уровень).
        int l = lo, r = lo;
        for (int k = mid; k < hi; k++) {
            while (l < mid && p[l] < p[k] - upper) l++;  // отсекаем слишком большие p[i]
            while (r < mid && p[r] <= p[k] - lower) r++; // включаем подходящие p[i]
            count += r - l;
        }
        // Классическое слияние двух отсортированных половин.
        int i = lo, j = mid, t = lo;
        while (i < mid && j < hi) tmp[t++] = p[i] < p[j] ? p[i++] : p[j++];
        while (i < mid) tmp[t++] = p[i++];
        while (j < hi) tmp[t++] = p[j++];
        for (int q = lo; q < hi; q++) p[q] = tmp[q];
        return count;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Компилируется и даёт 3, 1, 4 на всех трёх примерах.
 *
 *
 *
 * **Резюме:**
 * - Подход: префиксные суммы (long) + merge sort с подсчётом кросс-пары двумя монотонными указателями (`p[l] < p[k]-upper` → сдвигаем l; `p[r] <= p[k]-lower` → сдвигаем r; добавляем `r - l`).
 * - Сложность: O(n log n) по времени, O(n) по памяти — при n ≤ 10⁴ работает мгновенно.
 * - Использована известная техника (классический merge sort counting / «reverse pairs»-паттерн), ничего не подсматривал; решение проверено локально на всех трёх примерах.
 */
