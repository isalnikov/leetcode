/*
 * Alternative solution by qwen4-multilingual (LeetCode 187. repeated-dna-sequences).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d779032e9ffemT5Cctu7TjVezI (LC187 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

/**
 * 187. Repeated DNA Sequences (Повторяющиеся последовательности ДНК)
 * Дана строка s из букв A/C/G/T. Вернуть все 10-буквенные подстроки,
 * встречающиеся в s дважды или более (порядок не важен).
 *
 * Идея: скользящее окно длины 10. Проходим по строке один раз;
 * для каждого окна: если оно уже есть в множестве seen —
 * значит дубликат, добавляем его в repeated (множество, чтобы без дублей);
 * иначе кладём в seen.
 *
 * Сложность: время O(n) (окон n-9, каждое — O(1) в среднем),
 * память O(n) на множества (не более ~n строк по 10 символов).
 */
class Solution {
    public List<String> findRepeatedDnaSequences(String s) {
        List<String> result = new ArrayList<>();
        if (s == null || s.length() < 10) return result;

        Set<String> seen = new HashSet<>();      // уже просмотренные окна
        Set<String> repeated = new HashSet<>();  // окна, встречные повторно

        for (int i = 0; i + 10 <= s.length(); i++) {
            String window = s.substring(i, i + 10);
            if (!seen.add(window)) {             // add вернул false — окно уже было
                repeated.add(window);
            }
        }

        result.addAll(repeated);
        return result;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Подход: один проход скользящим окном длины 10, два HashSet — `seen` (уже встреченные) и `repeated` (дубликаты, автоматически без повторов).
 * - Сложность: время O(n), память O(n) — оптимально для задачи.
 * - Альтернатива с 20-битным кольцевым хэшем окна сэкономила бы память, ноHashSet-решение достаточно и короче.
 * - Приём известный (стандартное решение LeetCode 187), логику проверил локальным прогоном; без подглядывания в код.
 */
