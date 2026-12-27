/*
 * Alternative solution by qwen4-multilingual (LeetCode 58. length-of-last-word).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a3fcf20ffe6pMpXpxa3gvH9e (LC58 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача (LeetCode 58): вернуть длину последнего слова в строке,
    // слова разделены пробелами; строка гарантированно содержит хотя бы одно слово.
    //
    // Идея: идти с конца — сначала пропустить завершающие пробелы,
    // затем считать не-пробельные символы до первого пробела.
    //
    // Сложность: время O(n), память O(1).
    public int lengthOfLastWord(String s) {
        int i = s.length() - 1;

        // Пропускаем пробелы в конце строки.
        while (i >= 0 && s.charAt(i) == ' ') {
            i--;
        }

        // Считаем символы последнего слова.
        int length = 0;
        while (i >= 0 && s.charAt(i) != ' ') {
            length++;
            i--;
        }

        return length;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Итог:** Классический стандартный приём — один проход с конца строки: сначала отбрасываем хвостовые пробелы, затем считаем символы последнего слова. Временная сложность O(n), память O(1) — оптимально для этой задачи. Никаких подсматриваний, типичное решение LeetCode 58.
 */
