/*
 * Alternative solution by qwen4-multilingual (LeetCode 60. permutation-sequence).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a3cf851ffeIS21K6eSCC802E (LC60 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    // Задача 60 "Permutation Sequence": вернуть k-ю (1-индексированную)
    // перестановку чисел [1..n] в лексикографическом порядке.
    //
    // Идея (факториальная нумерация / метод блоков):
    // Фиксация первой цифры «съедает» (n-1)! перестановок.
    // Индекс цифры = (k-1) / (n-1)!, остаток ((k-1) % (n-1)!) — индекс среди оставшихся.
    // Так идём слева направо, вычёркивая использованные цифры.
    public String getPermutation(int n, int k) {
        // Факториалы: fact[i] = i!
        int[] fact = new int[n + 1];
        fact[0] = 1;
        for (int i = 1; i <= n; i++) fact[i] = fact[i - 1] * i;

        List<Character> avail = new ArrayList<>();
        for (char c = '1'; c <= '0' + n; c++) avail.add(c);

        StringBuilder sb = new StringBuilder();
        k--; // переводим в 0-индексацию
        for (int i = n; i > 0; i--) {
            int idx = k / fact[i - 1];       // какая по счёту доступная цифра
            sb.append(avail.remove(idx));    // берём и вычёркиваем
            k %= fact[i - 1];                // остаток внутри блока
        }
        return sb.toString();
    }
    // Сложность: O(n^2) время (удаление из ArrayList), O(n) память.
    // n <= 9, так что O(n!) перебор не нужен — решаем аналитически за O(n^2).
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Подход: факториальная система счисления — на каждом шаге цифра выбирается как `(k-1)/(n-1)!`-я из оставшихся, затем `k %= (n-1)!`.
 * - Сложность: O(n²) время, O(n) память при n ≤ 9.
 * - Метод хорошо известен (стандартная задача на факториальный базис), не подглядывал — классическое решение.
 */
