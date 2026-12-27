/*
 * Alternative solution by qwen4-multilingual (LeetCode 321. create-maximum-number).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d57474468ffej0F7SUI88hImxS (LC321 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

// Задача 321: собрать из двух массивов цифр (порядок внутри каждого
// сохраняется) самое большое число длины k.
//
// Идея (три шага):
// 1) maxSub(nums, t) — максимальная подпоследовательность длины t
//    через монотонный стек: пока вершина стека меньше текущей цифры
//    И остаётся достаточно элементов, чтобы добрать длину t, выбрасываем её.
// 2) merge(a, b) — слияние двух максимальных подпоследовательностей
//    в максимум: жадно берём цифру из того «хвоста», который лексикографикчески больше.
// 3) Перебираем, сколько цифр взять из nums1 (i) и из nums2 (k-i),
//    для каждой пары строим кандидатов и оставляем лучший.
//
// Сложность: O(k * (n1 + n2)) — k разбиений, каждое O(n) на построение
// подпоследовательностей и слияние.
class Solution {
    public int[] maxNumber(int[] nums1, int[] nums2, int k) {
        int[] best = null;
        // enumerate: i цифр из nums1, k-i из nums2
        for (int i = Math.max(0, k - nums2.length); i <= Math.min(k, nums1.length); i++) {
            int[] cand = merge(maxSub(nums1, i), maxSub(nums2, k - i));
            if (best == null || greater(cand, 0, best, 0)) best = cand;
        }
        return best;
    }

    // Максимальная подпоследовательность длины t (монотонный стек)
    private int[] maxSub(int[] nums, int t) {
        int[] st = new int[t];
        int top = 0;
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            int x = nums[i];
            // выбрасываем меньшие вершины, пока хватит элементов добрать t
            while (top > 0 && st[top - 1] < x && (top - 1) + (n - i) >= t) top--;
            if (top < t) st[top++] = x;
        }
        return Arrays.copyOf(st, t);
    }

    // Лексикографическое сравнение хвостов a[i:] и b[j:]
    private boolean greater(int[] a, int i, int[] b, int j) {
        while (i < a.length && j < b.length) {
            if (a[i] != b[j]) return a[i] > b[j];
            i++;
            j++;
        }
        // если один хвост кончился, длиннее — больше
        return (a.length - i) > (b.length - j);
    }

    // Жадное слияние: берём из того хвоста, который больше
    private int[] merge(int[] a, int[] b) {
        int i = 0, j = 0, idx = 0;
        int[] res = new int[a.length + b.length];
        while (i < a.length || j < b.length) {
            if (greater(a, i, b, j)) res[idx++] = a[i++];
            else res[idx++] = b[j++];
        }
        return res;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:** Классическое решение 321 («Create Maximum Number») — жадный подход из трёх частей: монотонный стек для максимальной подпоследовательности длины t, лексикографический компаратор хвостов и жадное слияние двух кандидатов; далее полный перебор разбиения k на i + (k−i) цифр из каждого массива. Сложность O(k·(n1+n2)), память O(n1+n2). Это известная техника (та же, что в задачах 402/321/1648-подобных на слияние), без подглядываний — реализовано по описанию алгоритма.
 */
