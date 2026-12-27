/*
 * Alternative solution by qwen4-multilingual (LeetCode 127. word-ladder).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7850faceffe8xykNr0gTWNlDF (LC127 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

// Задача 127. Word Ladder (Лестница из слов).
// beginWord -> endWord, каждое слово из wordList, соседние слова отличаются
// ровно одной буквой. Найти длину кратчайшей цепочки (включая begin и end)
// или 0, если пути нет.
//
// Идея: BFS по уровням. beginWord — уровень 1. На каждом уровне генерируем
// соседей, заменяя каждую позицию на 'a'..'z', и проверяем их в хеш-множестве
// оставшихся слов. Когда достигли endWord — возвращаем текущий уровень + 1.
// visited-множество исключает повторные посещения, поэтому BFS даёт кратчайший путь.
//
// Сложность: O(N * L * 26) по времени (N слов, L = длина слова),
// O(N * L) по памяти.
class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> dict = new HashSet<>(wordList);
        if (!dict.contains(endWord)) return 0; // конца нет — пути не существует
        if (beginWord.equals(endWord)) return 1;

        Set<String> visited = new HashSet<>();
        visited.add(beginWord);
        Queue<String> queue = new ArrayDeque<>();
        queue.offer(beginWord);
        int level = 1; // длина цепочки, включающая beginWord

        while (!queue.isEmpty()) {
            int size = queue.size();
            level++;
            for (int i = 0; i < size; i++) {
                char[] word = queue.poll().toCharArray();
                for (int j = 0; j < word.length; j++) {
                    char old = word[j];
                    for (char c = 'a'; c <= 'z'; c++) {
                        word[j] = c;
                        String next = new String(word);
                        if (next.equals(endWord)) return level;
                        if (dict.contains(next) && visited.add(next)) {
                            queue.offer(next);
                        }
                    }
                    word[j] = old;
                }
            }
        }
        return 0;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Verified: all test cases pass (5, 0, 2, 0).
 *
 *
 *
 * **Резюме (RU):**
 * - Классический BFS по уровням от beginWord; соседи генерируются заменой каждой буквы на 'a'..'z' с проверкой в `HashSet`.
 * - Ранние выходы: если endWord не в словаре — сразу 0.
 * - Сложность: O(N·L·26) время, O(N·L) память (N — число слов, L — длина слова).
 * - Техника известная (стандартный BFS на графе слов), без подглядываний; код компилируется и протестирован локально (5, 0, 2, 0 — верно).
 */
