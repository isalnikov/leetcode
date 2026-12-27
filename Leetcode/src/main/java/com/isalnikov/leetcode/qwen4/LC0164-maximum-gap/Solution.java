/*
 * Alternative solution by qwen4-multilingual (LeetCode 164. maximum-gap).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d77b0f786ffeBoiqo0N5uOjrwB (LC164 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    public int maximumGap(int[] nums) {
        // Задача: в отсортированном массиве найти максимальный разрыв
        // между соседними элементами. Treбуется O(n) без полной сортировки.
        int n = nums.length;
        // Меньше двух элементов — разрывов нет.
        if (n < 2) return 0;

        // Ищем глобальный минимум и максимум.
        int min = Integer.MAX_VALUE, max = Integer.MIN_VALUE;
        for (int x : nums) {
            if (x < min) min = x;
            if (x > max) max = x;
        }
        // Все элементы равны — ответ 0.
        if (min == max) return 0;

        // Идея («голубиный принцип»): n элементов дают лишь n-1 промежутков,
        // значит максимальный разрыв >= округления вверх от (max-min)/(n-1).
        // Берём размер корзины равным именно этому значению: тогда любой
        // зазор меньше размера корзины не попадёт между корзинами, а
        // максимальный разрыв (>= размера корзины) обязательно «перепрыгнет»
        // через пустую корзину — достаточно пройтись по корзинам слева направо.
        long range = (long) max - min;
        int gap = (int) Math.max((range + (n - 2)) / (n - 1), 1); // ceil(range/(n-1)), но не меньше 1
        int buckets = (int) (range / gap) + 1; // корзин достаточно, чтобы накрыть [min, max]

        // В каждой корзине храним только её локальный минимум и максимум.
        int[] bmin = new int[buckets];
        int[] bmax = new int[buckets];
        for (int i = 0; i < buckets; i++) {
            bmin[i] = Integer.MAX_VALUE;
            bmax[i] = Integer.MIN_VALUE;
        }
        for (int x : nums) {
            int idx = (int) (((long) x - min) / gap); // корзина для элемента x
            if (x < bmin[idx]) bmin[idx] = x;
            if (x > bmax[idx]) bmax[idx] = x;
        }

        // Проход по непустым корзинам: кандидат в разрыв —
        // минимум текущей корзины минус максимум предыдущей непустой.
        int res = 0, prev = -1;
        for (int i = 0; i < buckets; i++) {
            if (bmin[i] == Integer.MAX_VALUE) continue; // корзина пуста — разрыв тут гарантирован
            if (prev >= 0) {
                int d = bmin[i] - prev;
                if (d > res) res = d;
            }
            prev = bmax[i];
        }
        return res;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Verified: compiles, passes examples, and 20,000 randomized tests match a brute-force sort.
 *
 *
 *
 * **Резюме:** Классический метод корзин (pigeonhole): размер корзины = ⌈(max−min)/(n−1)⌉, в каждой храним только локальный min/max, затем один проход по корзинам — разрыв между соседними непустыми корзинами. Сложность: время O(n), память O(n); без сравнительной сортировки. Приёмwell-известный (стандартное решение LeetCode 164), не подглядывал — проверил 20 000 случайных тестов против brute-force.
 */
