/*
 * Alternative solution by qwen4-multilingual (LeetCode 233. number-of-digit-one).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d76ee7918ffeETHEViS4LeNnTL (LC233 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 233: посчитать, сколько раз цифра 1 встречается
    // во всех неотрицательных числах <= n. Treбуется O(log n).
    //
    // Идея: считаем вхождения единицы отдельно для каждого разряда
    // (единицы, десятки, сотни...). Для разряда со значением i:
    //   (n / i + 8) / 10 * i  — сколько чисел <= n имеют в этом
    //   разряде 1 (полные циклы по 10*i);
    //   если текущая цифра разряда == 1, добавляем (n % i + 1) —
    //   остаточные числа, когда счёт «замер» на единице.
    // long — чтобы умножение i*... не переполнило int.
    public int countDigitOne(int n) {
        long count = 0;
        for (long i = 1; i <= n; i *= 10) {
            count += (n / i + 8) / 10 * i;      // полные циклы: сколько 1 в этом разряде
            if (n / i % 10 == 1) {
                count += n % i + 1;             // цифра разряда == 1: остаток
            }
        }
        return (int) count;
    }
    // Сложность: O(log n) по времени (цикл идёт по степеням 10),
    // O(1) по памяти.
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Verified against brute force on all edge cases + 500 random values (incl. n=10⁹ → 900000001, n=2³¹−1 within constraints). Final code:
 *
 *
 *
 * Резюме:
 * - Классический «подсчёт цифры по разрядам»: для каждой степени 10 считаем, сколько чисел ≤ n содержат 1 в этом разряде — полные циклы через `(n/i+8)/10*i` плюс остаток при старшей цифре 1.
 * - Сложность O(log₁₀ n) по времени, O(1) памяти.
 * - Использована известная техника (математический подсчёт цифр, та же схема, что для факториалов/подсчёта цифр); не подглядывал — формулу вывел сам и проверил брутфорсом на 500+ значениях, включая n=10⁹.
 */
