/*
 * Alternative solution by qwen4-multilingual (LeetCode 71. simplify-path).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a2b11a3ffeZw7rUFGMbKNPoW (LC71 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

/**
 * LeetCode 71 — Simplify Path (Упрощение пути).
 *
 * Задача: дан абсолютный путь в Unix-стиле, вернуть его каноническую
 * упрощённую форму. '.' — текущая директория (игнорируется),
 * '..' — родительская (выход на уровень вверх), '//' — лишние слеши
 * (игнорируются), остальные сегменты — валидные имена.
 *
 * Идея (стек): рекурсивный спуск по директориям — это именно поведение
 * стека. Идём по сегментам пути, сплитнув по '/':
 *   - "" и "." — пропускаем;
 *   - ".."   — делаем pop (если стек не пуст);
 *   - иначе  — push имени.
 * В конце собираем стек в строку, префиксуя каждый элемент "/".
 *
 * Сложность: O(n) время, O(n) память (n — длина пути).
 */
class Solution {
    public String simplifyPath(String path) {
        // Стек имён директорий (LinkedList как Deque)
        Deque<String> stack = new ArrayDeque<>();

        // Разбиваем путь по '/' — пустые сегменты от '//' отсеются сами
        for (String part : path.split("/")) {
            if (part.isEmpty() || part.equals(".")) {
                continue; // "." и пустые сегменты не меняют путь
            }
            if (part.equals("..")) {
                if (!stack.isEmpty()) {
                    stack.pop(); // выходим на уровень вверх
                }
                // ".." в корне игнорируем — нельзя подняться выше "/"
            } else {
                stack.push(part); // обычное имя — заходим в директорию
            }
        }

        // Собираем канонический путь: "/a" + "/b" + ...
        StringBuilder sb = new StringBuilder();
        // Итерируемся в обратном порядке: pop даёт LIFO, а нам нужен порядок
        // от дна стека к вершине, поэтому используем итератор снизу...
        // Проще: достать элементы в правильном порядке через list.
        List<String> dirs = new ArrayList<>(stack);
        Collections.reverse(dirs); // stack: [c, b] (вершина = c) → [b, c]... 
        // На самом деле итератор ArrayDeque идёт от вершины; разворачиваем.
        for (String dir : dirs) {
            sb.append('/').append(dir);
        }

        return sb.length() == 0 ? "/" : sb.toString(); // пустой стек = корень
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (по-русски):**
 * - Классический подход со стеком: сплит по `/`, `push` имён, `pop` на `..`, пропуск `""` и `"."`.
 * - Сложность: время O(n), память O(n), где n — длина входного пути.
 * - técnica известная (stack-based path normalization); ничего не подглядывал, стандартное решение LeetCode 71.
 * - Нюанс: `..` в корне просто игнорируется, а пустой стек даёт `"/"` — покрывает краевые случаи `"/../"` → `"/"`.
 */
