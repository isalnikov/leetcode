/*
 * Alternative solution by qwen4-multilingual (LeetCode 179. largest-number).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d76864f12ffew8nq5uPf7Ydr8n (LC179 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    public String largestNumber(int[] nums) {
        // Задача: из массива неотрицательных чисел составить максимальное число.
        // Идея компаратора: для двух строк a и b сравниваем конкатенации b+a и a+b;
        // тот порядок, где конкатенация больше, идёт раньше.
        // ("9","34" -> "934" > "349", значит 9 идёт перед 34).
        String[] s = new String[nums.length];
        for (int i = 0; i < nums.length; i++) s[i] = String.valueOf(nums[i]);

        Arrays.sort(s, (a, b) -> (b + a).compareTo(a + b));

        StringBuilder sb = new StringBuilder();
        for (String t : s) sb.append(t);

        // Если все нули, результат начинается с '0' -> возвращаем "0".
        return sb.charAt(0) == '0' ? "0" : sb.toString();
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Резюме:
 * - Подход: сортировка строк кастомным компаратором `(a,b) -> (b+a).compareTo(a+b)`, затем конкатенация.
 * - Комплексность: O(n log n · L) по времени (L — длина числа), O(n) по памяти.
 * - Known technique — классическая «Largest Number» задача на жадном сравнении суффиксов; не подглядывал, стандартное решение.
 * -edge case `0,0` обрабатывается проверкой первого символа.
 */
