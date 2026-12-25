/*
 * Alternative solution by qwen4-multilingual (LeetCode 151. reverse-words-in-a-string).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d78168771ffeOraQKQJSNHOPho (LC151 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    // Задача 151: «Reverse Words in a String».
    // Дана строка s и слова, разделённые пробелами (возможны
    //.leading/trailing пробелы и множественные пробелы между словами).
    // Нужно вернуть строку с словами в обратном порядке,
    // разделёнными одинарным пробелом.
    //
    // Идея: разбить строку по пробельным символам, развернуть массив слов
    // и склеить их через одинарный пробел.
    // Инсайт: split("\\s+") после trim() автоматически схлопывает
    // любые серии пробелов, поэтому ручная обработка не нужна.
    public String reverseWords(String s) {
        String[] words = s.trim().split("\\s+");
        StringBuilder sb = new StringBuilder();
        // Разворот «на месте» двумя индексами — без выделения памяти.
        for (int i = words.length - 1; i >= 0; i--) {
            if (sb.length() > 0) sb.append(' ');
            sb.append(words[i]);
        }
        return sb.toString();
    }

    // Сложность: время O(n), где n — длина строки;
    // память O(n) на массив слов и результат.
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:**
 * - Подход: `s.trim().split("\\s+")` — одна регулярка убирает крайние и множественные пробелы, затем обход массива справа налево и сборка через `StringBuilder`.
 * - Сложность: O(n) по времени, O(n) по памяти.
 * - Приём — стандартный (split → reverse → join), ничего не подглядывал; реализация с `StringBuilder` вместо `String.join` — просто для контроля аллокаций, суть та же.
 */
