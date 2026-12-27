/*
 * Alternative solution by qwen4-multilingual (LeetCode 268. missing-number).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7670c69cffexZY7VysCqps6jG (LC268 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    public int missingNumber(int[] nums) {
        // Задача: в массиве n различных чисел из диапазона 0..n пропущено одно.
        // Идея: сумма всех n+1 значений равна n*(n+1)/2. Вычтем сумму массива —
        // остаток и есть недостающее число.
        long n = nums.length;
        long expected = n * (n + 1) / 2; // long — надёжно от переполнения
        long sum = 0;
        for (int x : nums) {
            sum += x;
        }
        // Сложность: O(n) время, O(1) память.
        return (int) (expected - sum);
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Подход: классическая формула суммы арифметической прогрессии — недостающее число равно n*(n+1)/2 минус сумма элементов массива. Сложность O(n) по времени и O(1) по памяти — оптимально. Использована известная техника (суммирование), без подглядываний; логика проверена на всех трёх примерах.
 */
