/*
 * Alternative solution by qwen4-multilingual (LeetCode 17. letter-combinations-phone).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a9b8ecaffewZFu2zmAXY3Etr (LC17 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    // Задача 17: «Буквосочетания номера телефона».
    // Дано слово из цифр 2-9 — вернуть все комбинации букв
    // по стандартной телефонной раскладке (2→"abc", ..., 9→"wxyz").
    //
    // Идея (бэктрекинг / DFS): перебираем цифры слева направо;
    // на каждом шаге пробуем все буквы текущей цифры, рекурсивно
    // идем дальше, а при возврате «откатываем» выбор — классический
    // перебор декартова произведения.
    public List<String> letterCombinations(String digits) {
        List<String> res = new ArrayList<>();
        if (digits == null || digits.isEmpty()) return res; // пустой ввод → пустой ответ
        String[] map = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
        backtrack(digits, 0, new StringBuilder(), res, map);
        return res;
    }

    private void backtrack(String digits, int idx, StringBuilder cur,
                           List<String> res, String[] map) {
        if (idx == digits.length()) {      // все цифры обработаны — готовая комбинация
            res.add(cur.toString());
            return;
        }
        String letters = map[digits.charAt(idx) - '0'];
        for (int i = 0; i < letters.length(); i++) {
            cur.append(letters.charAt(i)); // выбор
            backtrack(digits, idx + 1, cur, res, map);
            cur.deleteCharAt(cur.length() - 1); // откат (бэктрек)
        }
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:** Классический бэктрекинг (перебор декартова произведения): идём по цифрам, на каждой перебираем все её 3–4 буквы с откатом через `StringBuilder`. Сложность: времени O(4ⁿ · n) — в худшем случае (7/9) у каждой из n ≤ 4 цифр по 4 буквы; памяти O(n) на стек и буфер (без учёта выходного списка, он обязателен). Известный стандартный метод, без подглядываний.
 */
