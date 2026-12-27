/*
 * Alternative solution by qwen4-multilingual (LeetCode 43. multiply-strings).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a6cfd1affem5eYo5f8mKvOyh (LC43 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    public String multiply(String num1, String num2) {
        // Задача: умножить два неотрицательных целых, заданных строками (длина до 200).
        // BigInteger и прямое числовое преобразование запрещены.
        //
        // Идея — «умножение в столбик» с индексацией позиций:
        // цифра num1[i] (с конца) * num2[j] (с конца) попадает в позицию результата i+j,
        // а её перенос — в позицию i+j+1. Поэтому достаточно массива длиной m+n:
        // каждый раз кладём произведение в pos=i+j, а перенос перетекает в pos+1.
        //
        // Сложность: время O(m*n), память O(m+n).

        if (num1.equals("0") || num2.equals("0")) return "0"; // частный случай нуля

        int m = num1.length(), n = num2.length();
        int[] res = new int[m + n]; // позиция i хранит цифру (с учётом переносов)

        for (int i = m - 1; i >= 0; i--) {
            int d1 = num1.charAt(i) - '0';
            for (int j = n - 1; j >= 0; j--) {
                int d2 = num2.charAt(j) - '0';
                res[i + j + 1] += d1 * d2; // умножаем и сразу аккумулируем в позиции
            }
        }

        // Переносы: цифра = res[k] % 10, десятки уходят в старший разряд.
        for (int k = m + n - 1; k > 0; k--) {
            res[k - 1] += res[k] / 10;
            res[k] %= 10;
        }

        // Собираем строку, пропуская ведущие нули (первый разряд может быть нулевым).
        StringBuilder sb = new StringBuilder();
        for (int k = 0; k < m + n; k++) {
            if (sb.length() == 0 && res[k] == 0) continue; // пропуск ведущих нулей
            sb.append(res[k]);
        }
        return sb.toString();
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Классическое «умножение в столбик» в массив из `m+n` ячеек: произведение цифр `i, j` аккумулируется в позиции `i+j+1`, переносы распределяются одним проходом справа налево.
 * - Частный случай нуля обрабатывается отдельно, ведущие нули пропускаются при сборке ответа.
 * - Сложность: время O(m·n), память O(m+n) — оптимально для данного подхода.
 * - Приём известный (стандартное решение LeetCode 43), без подсказок; реализация с аккумуляцией `d1*d2` прямо в позицию — чуть экономнее наивного варианта с отдельным хранением переноса.
 */
