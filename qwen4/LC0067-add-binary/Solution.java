/*
 * Alternative solution by qwen4-multilingual (LeetCode 67. add-binary).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a320af1ffeBSEpNMZsKBM4e8 (LC67 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    public String addBinary(String a, String b) {
        // Задача 67 "Add Binary": даны двоичные строки a и b,
        // вернуть их сумму как двоичную строку.
        //
        // Идея (два указателя с конца): складываем поразрядно справа налево,
        // как в столбик: бит = (бит_a + бит_b + перенос) % 2, новый перенос = сумма / 2.
        // Результат дописываем в StringBuilder, затем разворачиваем.
        // Остаточный перенос (если остался после обоих указателей) — отдельный старший бит.
        int i = a.length() - 1;
        int j = b.length() - 1;
        int carry = 0;
        StringBuilder sb = new StringBuilder(Math.max(a.length(), b.length()) + 1);
        while (i >= 0 || j >= 0 || carry > 0) {
            int sum = carry;
            if (i >= 0) sum += a.charAt(i--) - '0';
            if (j >= 0) sum += b.charAt(j--) - '0';
            sb.append((char) ('0' + (sum & 1)));
            carry = sum >> 1;
        }
        return sb.reverse().toString();
        // Сложность: время O(n + m), память O(n + m) — n, m длины строк (до 1e4).
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Подход: классическое сложение в столбик двумя указателями с конца строк, бит + перенос, результат в StringBuilder с разворотом.
 * Сложность: O(n + m) по времени и памяти, один проход — оптимально, так как нужно прочитать весь ввод и вывести результат.
 * Остаточный перенос учтён в условии цикла (`|| carry > 0`), лишних проверок нет.
 * Известный стандартный приём (полное сложение), без подглядываний; арифметика через побитовые `& 1` и `>> 1` — микрооптимизация.
 */
