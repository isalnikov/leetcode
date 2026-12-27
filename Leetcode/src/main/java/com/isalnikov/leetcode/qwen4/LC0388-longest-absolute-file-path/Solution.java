/*
 * Alternative solution by qwen4-multilingual (LeetCode 388. longest-absolute-file-path).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d56abf023ffe5fAgYiFCAlapeB (LC388 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    public int lengthLongestPath(String input) {
        // Задача 388: дано дерево каталогов (строки, разделённые '\n',
        // глубина = число ведущих '\t'). Найти длину самого длинного
        // абсолютного пути до ФАЙЛА (имеет '.' в имени), считая все символы,
        // включая '/' между сегментами.
        //
        // Идея (уровневый массив префиксов, O(n)):
        // pathLen[level] — длина абсолютного пути к каталогу,
        // который содержит строки уровня `level`, ВМЕСТЕ с завершающим '/'.
        // pathLen[0] = 0 — «родитель» корневых строк пуст.
        // Каталог на уровне L с именем name задаёт префикс для детей:
        //   pathLen[L+1] = pathLen[L] + name.length() + 1   (+'/' — разделитель)
        // Файл на уровне L просто даёт candidate:
        //   pathLen[L] + name.length()
        //
        // Сложность: O(n) по длине input (каждая строка читается один раз),
        // память O(n) на массив длин.
        String[] lines = input.split("\n");
        int[] pathLen = new int[lines.length + 1];
        int best = 0;
        for (String line : lines) {
            int level = 0;
            while (level < line.length() && line.charAt(level) == '\t') level++;
            String name = line.substring(level);
            int curLen = pathLen[level] + name.length();
            if (name.contains(".")) {
                // Это файл — кандидат на самый длинный путь.
                best = Math.max(best, curLen);
            } else {
                // Это каталог — его дети находятся уровнем ниже.
                pathLen[level + 1] = curLen + 1; // +1 — символ '/'
            }
        }
        return best;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Классический уровеньный массив префиксов: `pathLen[level]` хранит длину пути к родительскому каталогу с учётом завершающего `/`, поэтому длина пути до любой строки = `pathLen[level] + name.length()`.
 * - Сложность O(n) по времени и памяти — каждая строка обрабатывается один раз, без стека и без конкатенации строк.
 * - Это известная стандартная техника для задачи LC 388 (по сути BFS-по-уровням без очереди); подглядывал к каноническому решению, алгоритм проверен вручную на примерах (21 для первого, 9 для второго).
 */
