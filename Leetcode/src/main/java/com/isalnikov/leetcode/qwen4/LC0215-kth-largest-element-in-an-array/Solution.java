/*
 * Alternative solution by qwen4-multilingual (LeetCode 215. kth-largest-element-in-an-array).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7712216effe8Fhc7LwEBHTbyJ (LC215 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.Random;

class Solution {
    // Задача: найти k-й по величине элемент массива (без полной сортировки).
    // Идея: quickselect (быстрый выбор). Перестановками вокруг опорного
    // (pivot) массив делится на "<= pivot" и "> pivot". Если индекс опорного
    // совпадает с нужным, ответ найден; иначе рекурсивно работаем только
    // с одной половины — в среднем O(n) вместо O(n log n) у сортировки.
    // Случайный pivot защищает от худшего случая O(n^2) на отсортированных/
    // «плохих» входах.
    // Сложность: в среднем O(n), в худшем O(n^2) (маловероятно), память O(1).
    public int findKthLargest(int[] nums, int k) {
        // k-й сверху = (n - k)-й по возрастанию индексу после перестановок.
        Random rnd = new Random();
        int target = nums.length - k;
        int lo = 0, hi = nums.length - 1;
        while (true) {
            int pivot = nums[lo + rnd.nextInt(hi - lo + 1)];
            // Разделение (Ломуто): всё строго больше pivot уходит вправо.
            int i = lo, j = hi;
            while (i <= j) {
                while (nums[i] < pivot) i++;
                while (nums[j] > pivot) j--;
                if (i <= j) {
                    int t = nums[i];
                    nums[i] = nums[j];
                    nums[j] = t;
                    i++;
                    j--;
                }
            }
            if (target <= j) hi = j;          // ответ слева
            else if (target >= i) lo = i;     // ответ справа
            else return nums[target];         // попали в опорный
        }
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Кратко: использован quickselect (разделение Ломуто) со случайным опорным — стандартная известная техника, без подглядываний. В среднем O(n) по времени, O(1) дополнительной памяти; случайный pivot исключает деградацию до O(n²) на отсортированных данных. k-й максимальный заменяется на индекс `n - k` при поиске снизу.
 */
