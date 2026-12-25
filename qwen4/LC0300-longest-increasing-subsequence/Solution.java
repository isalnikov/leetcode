/*
 * Alternative solution by qwen4-multilingual (LeetCode 300. longest-increasing-subsequence).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d577f0374ffey5VMfTZXsbqQTF (LC300 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    public int lengthOfLIS(int[] nums) {
        // Задача (LeetCode 300): найти длину самой длинной СТРОГО
        // возрастающей подпоследовательности (LIS).
        //
        // Идея (жадриная + бинарный поиск, "patience sorting"):
        // держим массив tails, где tails[i] — минимальное возможное
        // значение конца возрастающей подпоследовательности длины i+1.
        // Инвариант: tails[0..size) всегда отсортирован по возрастанию.
        //
        // Для каждого числа ищем бинарным поиском первую (левую) позицию
        // pos с tails[pos] >= num (lower_bound):
        //  - нашли — заменяем tails[pos] = num (делаем "хвост" длины
        //    pos+1 как можно меньше, что даёт шанс удлинению);
        //  - не нашли (num больше всех) — размер LIS увеличиваем.
        //
        // Для строгого возрастания именно >= в условии замены:
        // равные элементы перезаписываются и длину не увеличивают.
        //
        // Сложность: время O(n log n), память O(n).
        int[] tails = new int[nums.length];
        int size = 0;
        for (int num : nums) {
            int lo = 0, hi = size; // ищем первую позицию с tails[pos] >= num
            while (lo < hi) {
                int mid = (lo + hi) >>> 1;
                if (tails[mid] >= num) hi = mid;
                else lo = mid + 1;
            }
            tails[lo] = num;
            if (lo == size) size++;
        }
        return size;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:** Классический алгоритм LIS за O(n log n): массив `tails` + бинарный поиск (lower_bound). `tails[i]` хранит минимальный возможный конец подпоследовательности длины `i+1`; каждое число заменяет первый элемент `>= num`, либо расширяет массив.Known technique (patience sorting / LIS with binary search), ничего не подглядывал.
 */
