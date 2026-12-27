/*
 * Alternative solution by qwen4-multilingual (LeetCode 166. fraction-to-recurring-decimal).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d77ac0e6affek2nwqYwiRpVtnR (LC166 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

// Задача 166: Fraction to Recurring Decimal.
// Деление numerator/denominator в строку; повторяющаяся дробная часть — в скобках.
// Идея: классическое «деление столбиком». Остаток после каждого шага либо становится 0,
// либо в итоге повторяется — как только остаток встречается снова, начинается цикл.
// HashMap<остаток, индекс в строке> позволяет вставить '(' точно перед циклом и ')' в конце.
class Solution {
    public String fractionToDecimal(int numerator, int denominator) {
        if (numerator == 0) return "0";
        StringBuilder sb = new StringBuilder();
        // Знак: минус, только если знаки разные (переводим в long от переполнения)
        if ((numerator < 0) ^ (denominator < 0)) sb.append('-');
        long n = Math.abs((long) numerator);
        long d = Math.abs((long) denominator);
        // Целая часть
        sb.append(n / d);
        long rem = n % d;
        if (rem == 0) return sb.toString();
        sb.append('.');
        // Дробная часть: карта остаток -> позиция, с которой он появился
        Map<Long, Integer> pos = new HashMap<>();
        while (rem != 0) {
            if (pos.containsKey(rem)) {
                // Остаток повторился: обрываем строку и закрываем скобку цикла
                sb.insert(pos.get(rem), '(');
                sb.append(')');
                break;
            }
            pos.put(rem, sb.length());
            rem *= 10;
            sb.append(rem / d);
            rem %= d;
        }
        return sb.toString();
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Резюме:
 * - Подход: «деление столбиком» — целая часть + цифры дробной части, мапа остатков `HashMap<Long, Integer>` для детекта цикла; при повторе остатка вставляем `(` и `)`.
 * - Perfe: `Math.abs((long)...)` спасает от переполнения при `-2^31`.
 * - Сложность: O(L) времени, O(L) памяти, где L — длина неповторяющегося префикса (остатков не больше d).
 * - Приём известный (стандартное решение LeetCode 166), без подглядываний — рассуждение про повторяющиеся остатки.
 */
