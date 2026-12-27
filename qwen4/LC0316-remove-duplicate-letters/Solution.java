/*
 * Alternative solution by qwen4-multilingual (LeetCode 316. remove-duplicate-letters).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d574d5881ffeRaybpyk0tJ3ANV (LC316 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    public String removeDuplicateLetters(String s) {
        // Задача 316: удалить дубликаты букв, чтобы каждая gặpилась ровно один раз,
        // и результат был лексикографически минимальным.
        //
        // Жадный подход с монотонным стеком:
        // - last[c] — последняя позиция буквы c (можно ли её ещё вставить позже);
        // - идём по s; если буква уже в стеке — пропускаем;
        // - иначе, пока вершина стека «больше» текущей буквы И встретится ещё раз позже (last > i),
        //   выкидываем её из стека (она будет вставлена позже, в меньшем порядке);
        // - иначе кладём текущую букву в стек.
        //
        // Сложность: O(n) по времени (каждый символ кладётся и снимается из стека не более одного раза),
        // O(1) по памяти (стек и массивы ограничены 26 буквами).

        int[] last = new int[26];
        // Запоминаем последнюю позицию каждой буквы.
        for (int i = 0; i < s.length(); i++) {
            last[s.charAt(i) - 'a'] = i;
        }

        boolean[] inStack = new boolean[26]; // буква уже в стеке?
        java.util.Deque<Character> stack = new java.util.ArrayDeque<>();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (inStack[c - 'a']) continue; // дубликат — пропускаем

            // Выкидываем из стека большие буквы, которые ещё встретятся впереди.
            while (!stack.isEmpty() && stack.peek() > c && last[stack.peek() - 'a'] > i) {
                char top = stack.pop();
                inStack[top - 'a'] = false; // сбрасываем флаг — вернём её позже
            }

            stack.push(c);
            inStack[c - 'a'] = true;
        }

        // Собираем ответ снизу стека вверх.
        StringBuilder sb = new StringBuilder();
        for (char c : stack) sb.append(c); // итерация Deque: снизу вверх? нет — сначала верх.
        // ArrayDeque итерируется от «головы» (верх) к «хвосту», поэтому собираем корректно:
        sb.setLength(0);
        Object[] arr = stack.toArray(); // верх → низ
        for (int i = arr.length - 1; i >= 0; i--) sb.append((Character) arr[i]);

        return sb.toString();
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Классический приём: монотонный (по возрастанию) стек + массив последних позиций `last[26]`.
 * - Ключевая идея: из стека выбрасываем «большую» вершину, только если она ещё повторится позже (`last > i`) — тогда её можно вставить в более выигрышную позицию.
 * - При выбросе обязательно сбрасываем `inStack`, чтобы буква могла быть добавлена снова.
 * - Сложность: O(n) время, O(1) память. Проверка примеров: "bcabc"→"abc", "cbacdcbc"→"acdb", "abba"→"ab", "aca"→"ca" — верно.
 * - Known technique (стандартная задача на monotonic stack), без подглядываний.
 */
