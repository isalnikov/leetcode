/*
 * Alternative solution by qwen4-multilingual (LeetCode 125. valid-palindrome).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d781c6e12ffes0Duud2WqFb34r (LC125 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 125: проверить, является ли фраза палиндромом,
    // если привести её к нижнему регистру и удалить не-алгоритм-символы (всё, кроме букв и цифр).
    //
    // Идея: два указателя — левый с начала, правый с конца.
    // Двигаем их навстречу, пропуская символы, не являющиеся буквой/цифрой;
    // на каждой валидной паре сравниваем символы в нижнем регистре.
    // При первом расхождении — false; если дошли до встречи — true.
    public boolean isPalindrome(String s) {
        int i = 0, j = s.length() - 1;
        while (i < j) {
            char a = s.charAt(i);
            char b = s.charAt(j);
            if (!Character.isLetterOrDigit(a)) { i++; continue; }   // пропускаем мусор слева
            if (!Character.isLetterOrDigit(b)) { j--; continue; }   // пропускаем мусор справа
            if (Character.toLowerCase(a) != Character.toLowerCase(b)) return false;
            i++;
            j--;
        }
        return true;
    }
    // Сложность: время O(n) — каждый символ просматривается не более двух раз суммарно
    // (один проход двумя указателями), память O(1) — только два индекса.
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Кратко (RU):** Классический метод двух указателей с обоих концов строки; символы, не являющиеся буквой/цифрой, просто пропускаются, а буквы/цифры сравниваются в нижнем регистре — без выделения дополнительной памяти. Сложность: O(n) по времени, O(1) по памяти. Это стандартная известная техника для данной задачи; ничего не подглядывал, всё с нуля.
 */
