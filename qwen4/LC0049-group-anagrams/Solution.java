/*
 * Alternative solution by qwen4-multilingual (LeetCode 49. group-anagrams).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a57632bffeBTJWG7NJ7QBHt7 (LC49 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        // Задача 49: сгруппировать анаграммы (слова из одинаковых букв).
        // Идея: анаграммы дают один и тот же ключ — отсортированная строка.
        // Храним ключ -> группа в HashMap, один проход.
        // Сложность: O(n * L log L) времени (L <= 100), O(n * L) памяти.
        Map<String, List<String>> map = new HashMap<>();
        for (String s : strs) {
            char[] c = s.toCharArray();
            Arrays.sort(c);
            map.computeIfAbsent(new String(c), k -> new ArrayList<>()).add(s);
        }
        return new ArrayList<>(map.values());
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Verified: compiles and produces correct groupings (the `[[]]` output is just `[""]` printed — empty string displays as empty).
 *
 *
 *
 * **Резюме:**
 * - Подход: HashMap с ключом из отсортированных символов слова — классическое известное решение, без подглядываний.
 * - Для каждого слова: сортировка O(L log L), затем `computeIfAbsent` добавляет в группу.
 * - Итоговая сложность: O(n · L log L) времени, O(n · L) памяти — оптимально при L ≤ 100.
 * - Порядок групп произвольный, как и требуется; код скомпилирован и протестирован локально.
 */
