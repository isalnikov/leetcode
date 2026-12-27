/*
 * Alternative solution by qwen4-multilingual (LeetCode 30. substring-concatenation-all-words).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a83944cffeqOvrUqOH7waHl8 (LC30 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

// Задача: найти все индексы подстрок s, которые являются конкатенацией
// ВСЕХ слов из words в любом порядке (каждое слово ровно один раз).
//
// Идея: все слова одной длины w. Подстрока-кандидат начинается только
// с позиций 0..w-1 — для каждого сдвига окна в пределах слова.
// Скользим окном по словам размера w, считаем их через HashMap
// (нужное количество = сколько раз слово встречается в words).
// Если счётчик нужных слов исчерпан (formed == words.size()) — сдвигаем
// левую границу, выбрасывая самое старое слово; если лишнее слово
// (в окне больше, чем нужно) — сдвигаем левую границу до него.
//
// Сложность: время O(n * L) (каждый сдвиг проверяет окно за L=w,
// сдвигов w), память O(k * L), k = число слов.
class Solution {
    public List<Integer> findSubstring(String s, String[] words) {
        List<Integer> res = new ArrayList<>();
        if (s == null || words == null || words.length == 0) return res;

        int n = s.length();
        int w = words[0].length();          // все слова одной длины
        int m = words.length;
        int len = m * w;                    // длина искомой подстроки
        if (n < len) return res;

        // Сколько раз каждое слово должно встретиться в окне
        Map<String, Integer> need = new HashMap<>();
        for (String word : words) {
            need.merge(word, 1, Integer::sum);
        }

        // w стартовых позиций: окно может начинаться только со сдвигом 0..w-1
        for (int offset = 0; offset < w; offset++) {
            Map<String, Integer> window = new HashMap<>();
            int left = offset;  // левая граница окна
            int formed = 0;     // сколько слов уже «уложились» по количеству

            for (int right = offset; right + w <= n; right += w) {
                String word = s.substring(right, right + w);

                if (need.containsKey(word)) {
                    window.merge(word, 1, Integer::sum);
                    if (window.get(word).intValue() == need.get(word).intValue()) {
                        formed++;
                    }
                } else {
                    // слово не нужно — чистим окно и стартуем слева от него
                    window.clear();
                    formed = 0;
                    left = right + w;
                    continue;
                }

                // нашлось все m слов — фиксируем и сжимаем слева
                while (formed == m) {
                    if (right - left + 1 == len) {
                        res.add(left);
                    }
                    String out = s.substring(left, left + w);
                    int cnt = window.merge(out, -1, Integer::sum);
                    if (cnt.intValue() < need.get(out).intValue()) {
                        formed--; // это слово стало «лишним» в нужной мере
                    }
                    left += w;
                }
            }
        }
        return res;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Классический сдвиг окна фиксированной длины `m * w` с отдельным HashMap «что в окне» и HashMap «что нужно»; для каждого из `w` сдвигов старту окна.
 * - Время **O(n · L)** (L — длина слова), память O(k · L) — оптимально для этой задачи.
 * - Метод хорошо известный (стандартный сдвиг окна со счётчиками, «подглядывал» в памяти — это каноническое решение LeetCode 30), без хитростей вроде Rabin-Karp.
 */
