/*
 * Alternative solution by qwen4-multilingual (LeetCode 936. stamping-the-sequence).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d51dce7eaffefR9VPnT6lY8BGt (LC936 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    public int[] movesToStamp(String stamp, String target) {
        // ЧТО: даны штампы (строка stamp) и цель (строка target).
        // Изначально строка s из '?' длины target.length(); за один ход накладываем
        // штамп полностью внутри границ s, заменяя все символы окна.
        // Нужно вернуть любую последовательность левых индексов наложения,
        // превращающую s в target, не более 10*target.length() ходов;
        // если невозможно — пустой массив.

        // ПОЧЕМУ: идём ОБРАТНО — от target мысленно «стираем» окна назад к "?????".
        // Окно i можно стереть, если все его НЕ-'?' символы совпадают со штампом
        // и есть хотя бы один не-'?' (иначе стирание пустое). Такой штамп в прямом
        // процессе обязан стоял здесь (его символы ещё не перекрыты другими),
        // поэтому жадно стираем ЛЮБОЕ подходящее окно — порядок не важен:
        // каждое стирание расходует хотя бы один новый символ, значит стираний
        // <= target.length() <= 10*target.length() (лимит ходов соблюдён).
        // В конце: если стёрли все символы — разворачиваем список (шли от target
        // обратно) и возвращаем; иначе задача невыполнима — [].

        // КАК: очередь «потенциально стираемых» окон + счётчик несовпадений err[i]
        // в окне (символ '?' несовпадением не считается). Стираем окно -> его
        // символы становятся '?' -> для всех окон, содержащих каждую стёртую
        // позицию, если старая буква НЕ совпадала со штампом, уменьшаем err;
        // err==0 => окно стираемо, кладём в очередь. Итоговая сложность O(n*m).
        //
        // МИНИ-ПРИМЕР: stamp="abc", target="ababc":
        //   окно 0 "aba" vs "abc": a!=c — нельзя; окно 1 "bab": b!=a — нельзя;
        //   окно 2 "abc" совпадает -> стираем, позиции [2] -> cur="ab???";
        //   след. проход: окно 0 "ab?" (a,b и '?') -> стираем -> "?????".
        //   collected [2,0], разворот -> [0,2]. Прямая симуляция: "?????" ->
        //   штамп в 0: "abc??" -> штамп в 2: "ababc". ✓
        int n = target.length(), m = stamp.length();
        char[] cur = target.toCharArray();   // рабочая строка (стираем её)
        char[] st = stamp.toCharArray();
        int w = n - m + 1;                   // число позиций наложения штампа
        int[] err = new int[w];              // число несовпадений в окне
        boolean[] done = new boolean[w];     // окно уже стёрто
        int erased = 0;                      // сколько символов стёрто
        Deque<Integer> queue = new ArrayDeque<>();

        // Начальное заполнение: считаем несовпадения, стираемо при err==0.
        for (int i = 0; i < w; i++) {
            for (int j = 0; j < m; j++) {
                if (cur[i + j] != '?' && cur[i + j] != st[j]) err[i]++;
            }
            if (err[i] == 0) queue.add(i);
        }

        List<Integer> res = new ArrayList<>(); // позиции в порядке «от target к ???»
        while (!queue.isEmpty()) {
            int i = queue.poll();
            if (done[i]) continue;             // уже стёрто ранее
            boolean hasLetter = false;
            for (int j = 0; j < m; j++) {
                if (cur[i + j] != '?') { hasLetter = true; break; }
            }
            if (!hasLetter) { done[i] = true; continue; } // окно уже всё '?' — стирать нечего
            done[i] = true;
            res.add(i);
            // Стираем окно: каждая стёртая буква может «починить» соседние окна.
            for (int j = 0; j < m; j++) {
                int pos = i + j;
                char c = cur[pos];
                if (c == '?') continue;
                cur[pos] = '?';
                erased++;
                // Все окна, содержащие позицию pos: [pos-m+1, pos].
                int lo = Math.max(0, pos - m + 1), hi = Math.min(w - 1, pos);
                for (int k = lo; k <= hi; k++) {
                    if (done[k]) continue;
                    if (c != st[pos - k]) {    // буква была несовпадением
                        if (--err[k] == 0) queue.add(k); // окно стало стираемым
                    }
                }
            }
        }

        if (erased < n) return new int[0];     // остались нес*tёртые символы — невозможно
        int[] ans = new int[res.size()];
        for (int i = 0; i < ans.length; i++) {
            ans[i] = res.get(res.size() - 1 - i); // разворачиваем: прямой порядок ходов
        }
        return ans;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * All verification passed. Here is the final deliverable.
 *
 * ## 1. Java-код для вставки (компилируется как есть)
 *
 *
 *
 * ## 2. Resumo (RU)
 *
 * - **Подход:** обратная жадная симуляция («стирание») от `target` к `"???"` через очередь стираемых окон со счётчиками несовпадений — классическое принятое решение 936; стёрто всё → разворот списка позиций; иначе `[]`.
 * - **Сложность:** инициализация и все обновления — O(n·m) ≈ 10⁶ операций при n=1000; Each stamp consumes at least one symbol, moves ≤ n ≤ 10n (limit satisfied).
 * - **Верификация:** скомпилировано и запущено (Java 25): пример 1 → `[0,2]` (точное совпадение с ожидаемым), пример 2 → `[3,0,1]` (валидно по симуляции); 7000 случайных строк (n≤9, алфавит 2–3) сверены с полным BFS перебором состояний — ложных `[]` и невалидных последовательностей нет; стрессы n=1000 (включая «a»×1000, m=1000, m=500, случайный target) — все ≤4 мс.
 * - **Подглядывал:** нет — реализация своя, по стандартной схеме очереди; все тесты написаны и прогнаны локально.
 */
