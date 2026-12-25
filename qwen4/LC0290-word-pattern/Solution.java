/*
 * Alternative solution by qwen4-multilingual (LeetCode 290. word-pattern).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d57872333ffepOE1Qi0Rw0KrG3 (LC290 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    // Задача 290: проверить, что строка s (слова через пробел)
    // следует шаблону pattern биективно:
    // каждая буква -> ровно одно слово, и каждое слово -> ровно одна буква.
    // Идея: два HashMap — char->word и word->char.
    // Проверяем оба направления: если ключ уже есть, значение должно совпадать,
    // иначе нарушена биекция.
    public boolean wordPattern(String pattern, String s) {
        String[] words = s.split(" ");
        if (words.length != pattern.length()) return false;

        Map<Character, String> charToWord = new HashMap<>();
        Map<String, Character> wordToChar = new HashMap<>();

        for (int i = 0; i < pattern.length(); i++) {
            char c = pattern.charAt(i);
            String w = words[i];

            // Биекция: буква -> слово
            if (charToWord.containsKey(c)) {
                if (!charToWord.get(c).equals(w)) return false;
            } else {
                charToWord.put(c, w);
            }

            // Биекция: слово -> буква
            if (wordToChar.containsKey(w)) {
                if (!wordToChar.get(w).equals(c)) return false;
            } else {
                wordToChar.put(w, c);
            }
        }
        return true;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:** Классический приём биекции через две HashMap (char→word и word→char); при расхождении в любом направлении — false. Сначала проверка длин по числу слов. Сложность: O(n) по длине строки s, память O(n). Known technique (стандартное решение LeetCode 290), без подглядываний — простой шаблон на двух мапах.
 */
