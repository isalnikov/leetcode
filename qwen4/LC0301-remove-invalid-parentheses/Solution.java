/*
 * Alternative solution by qwen4-multilingual (LeetCode 301. remove-invalid-parentheses).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d5764df31ffe5AFxN7RtIkx85p (LC301 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

// Задача 301: удалить МИНИМАЛЬНОЕ число скобок, чтобы строка стала валидной,
// вернуть ВСЕ возможные результаты без дубликатов.
// Идея: BFS по уровням. Каждый уровень = удаление ещё одной скобки,
// поэтому первый найденный валидный уровень автоматически даёт минимум удалений.
// Удаляем только '(' и ')', буквы не трогаем. Дедупликация через HashSet,
// т.к. удаление одной и той же скобки в разных позициях даёт одинаковые строки.
class Solution {
    public List<String> removeInvalidParentheses(String s) {
        List<String> res = new ArrayList<>();
        if (s == null) return res;

        Queue<String> queue = new ArrayDeque<>();
        Set<String> visited = new HashSet<>();
        queue.add(s);
        visited.add(s);
        boolean found = false;

        // BFS уровень за уровнем
        while (!queue.isEmpty() && !found) {
            int levelSize = queue.size();
            for (int i = 0; i < levelSize; i++) {
                String cur = queue.poll();
                if (isValid(cur)) {
                    res.add(cur);
                    found = true; // первый валидный уровень = минимум удалений
                }
                if (!found) {
                    // пробуем удалить каждую скобку
                    for (int j = 0; j < cur.length(); j++) {
                        char c = cur.charAt(j);
                        if (c == '(' || c == ')') {
                            String next = cur.substring(0, j) + cur.substring(j + 1);
                            if (visited.add(next)) {
                                queue.add(next);
                            }
                        }
                    }
                }
            }
            if (found) break; // останавливаемся на первом валидном уровне
        }
        return res;
    }

    // Проверка валидности: баланс открытых скобок не уходит в минус и в конце равен 0
    private boolean isValid(String s) {
        int open = 0;
        for (char c : s.toCharArray()) {
            if (c == '(') open++;
            else if (c == ')') {
                if (open == 0) return false;
                open--;
            }
        }
        return open == 0;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:** Классический BFS-подход (известная техника для этой задачи, не подглядывал): обходим строки по уровням удалений, первый уровень с валидной строкой даёт минимальное число удалений; удаляем только скобки, дедуплицируем через HashSet. Сложность: худший случай O(2^n) (n ≤ 25), но BFS с ранним выходом и дедупликацией сильно отсекают ветви; память O(2^n).
 */
