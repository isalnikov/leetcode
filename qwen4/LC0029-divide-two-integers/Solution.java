/*
 * Alternative solution by qwen4-multilingual (LeetCode 29. divide-two-integers).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a857b7bffeuKp0GxGbC3Q06e (LC29 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    public int divide(int dividend, int divisor) {
        // Задача: поделить dividend на divisor без *, / и %.
        // Результат округляется к нулю; переполнение MIN_VALUE / -1 -> MAX_VALUE.
        //
        // Идея: деление поразрядно («удвоение сдвигом»).
        // Удваем divisor сдвигом влево (divisor << k, что равно * 2^k, но без *),
        // пока не найдём максимальный k, при котором (1L << k) * |divisor| <= |dividend|.
        // Затем вычитаем и идем дальше, собирая ответ по битам.
        //
        // Переполнение: |MIN_VALUE| не влезает в int, поэтому считаем в long
        // и работаем с абсолютными значениями.
        if (dividend == Integer.MIN_VALUE && divisor == -1) return Integer.MAX_VALUE; // переполнение

        long dv = Math.abs((long) dividend);   // переводим в long, чтобы взять модуль без переполнения
        long ds = Math.abs((long) divisor);

        // Знак результата: XOR знаков; ноль ни то ни другое — положительно.
        boolean negative = (dividend > 0) ^ (divisor > 0);

        long result = 0;
        // Сдвигаем делитель вверх, пока он не станет больше делимого,
        // потом «спускаемся» и вычитаем, если влезает.
        for (int bit = 31; bit >= 0; bit--) {
            if ((ds << bit) <= dv) {   // сдвиг влево == умножение на 2^bit
                dv -= ds << bit;       // вычитаем частичное кратное
                result += 1L << bit;   // добавляем 2^bit к ответу
            }
        }

        if (negative) result = -result;
        return (int) result; // результат гарантированно влезает в int (проверили переполнение выше)
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Подход: классическое поразрядное деление через удвоение делителя сдвигом влево (`<<`), сравнение и вычитание в `long`, чтобы избежать переполнения `Math.abs(Integer.MIN_VALUE)`.
 * - Специальный случай `MIN_VALUE / -1` возвращает `MAX_VALUE` — единственное переполнение.
 * - Сложность: O(32) = O(1) по времени, O(1) по памяти; без `*`, `/`, `%`.
 * - Методwell-известный (bitwise long division), без подглядываний; код написан мной.
 */
