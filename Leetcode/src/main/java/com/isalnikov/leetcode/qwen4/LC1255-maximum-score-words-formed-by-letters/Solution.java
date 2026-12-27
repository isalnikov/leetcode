/*
 * Alternative solution by qwen4-multilingual (LeetCode 1255. maximum-score-words-formed-by-letters).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d518b585affer2iJv514NNGwtF (LC1255 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    // ЧТО: даны слова words, набор букв letters (могут повторяться) и очки score[c]
    // каждой буквы; нужно выбрать подмножество слов так, чтобы суммарно использованные
    // буквы не превышали запас letters, и максимизировать сумму очков использованных букв.
    // Каждое слово можно взять не более одного раза.
    //
    // ПОЧЕМУ: слов не более 14, поэтому можно перебрать все 2^14 подмножеств методом
    // перебора с возвратом (backtracking/DFS): на каждом шаге для очередного слова
    // пробуем два варианта — «не брать» и «взять» (только если в текущем запасе хватает
    // ВСЕХ букв слова). При взятии вычитаем счётчики букв и добавляем очки слова,
    // после рекурсии возвращаем буквы обратно. Так перебираются все допустимые
    // подмножества, и мы берём максимум. 2^14 = 16384 листьев — работает мгновенно.
    // Дополнительно слова, которым не хватает букв даже при полном запасе, можно
    // заранее отбросить (оптимизация, не обязательна).
    //
    // КАК: считаем avail[26] — сколько каких букв есть; для каждого слова — его счётчики
    // букв wc[i][26] и вес wScore[i] (сумма очков его букв); запускаем DFS.
    //
    // МИНИ-ПРИМЕР: words=["dog","cat","dad","good"], буквы a,a,c,d,d,d,g,o,o.
    // Берём "dad" (d+a+d = 5+1+5 = 11) и "good" (g+o+o+d = 3+2+2+5 = 12) → 23.
    // Вариант "dog"(5+2+3=10)+"dad"(11) = 21 < 23. ("cat" и "dog"+"good" не проходят
    // по буквам.) Максимум = 23.
    private int best;

    public int maxScoreWords(String[] words, char[] letters, int[] score) {
        int[] avail = new int[26];
        for (char ch : letters) avail[ch - 'a']++;

        int n = words.length;
        // Предподсчёт: счётчики букв каждого слова и его очки (чтобы в DFS не считать их заново).
        int[][] wc = new int[n][26];
        int[] wScore = new int[n];
        for (int i = 0; i < n; i++) {
            for (char ch : words[i].toCharArray()) {
                wc[i][ch - 'a']++;
                wScore[i] += score[ch - 'a'];
            }
        }

        // Отбрасываем слова, которым не хватает букв даже при полном запасе:
        // взять их всё равно никогда не получится.
        boolean[] feasible = new boolean[n];
        for (int i = 0; i < n; i++) {
            boolean ok = true;
            for (int c = 0; c < 26; c++) {
                if (wc[i][c] > avail[c]) { ok = false; break; }
            }
            feasible[i] = ok;
        }

        best = 0;
        dfs(avail, wc, wScore, feasible, 0, 0);
        return best;
    }

    private void dfs(int[] avail, int[][] wc, int[] wScore,
                     boolean[] feasible, int idx, int curScore) {
        if (curScore > best) best = curScore;   // фиксируем лучший результат на текущем пути
        if (idx == wc.length) return;           // все слова обработаны

        // Вариант 1: ВЗЯТЬ слово idx, если все его буквы есть в текущем запасе.
        if (feasible[idx]) {
            boolean canTake = true;
            for (int c = 0; c < 26; c++) {
                if (wc[idx][c] > avail[c]) { canTake = false; break; }
            }
            if (canTake) {
                for (int c = 0; c < 26; c++) avail[c] -= wc[idx][c];        // тратим буквы
                dfs(avail, wc, wScore, feasible, idx + 1, curScore + wScore[idx]);
                for (int c = 0; c < 26; c++) avail[c] += wc[idx][c];        // возврат букв (backtrack)
            }
        }

        // Вариант 2: ПРОПУСТИТЬ слово idx.
        dfs(avail, wc, wScore, feasible, idx + 1, curScore);
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Verified. Here is the final deliverable:
 *
 * ## 1. Java-код для вставки на leetcode.com
 *
 *
 *
 * ## 2. Резюме (RU)
 *
 * - **Подход:** DFS с возвратом (backtracking) по словам: для каждого слова два ветвления — взять (если хватает всех букв) или пропустить; при взятии буквы вычитаются, после рекурсии возвращаются; в лиSTEM берётся максимум накопленных очков.
 * - **Сложность:** O(2^n · (L + 26)), где n ≤ 14 (≤16384 листьев), L ≤ 15 — мгновенно; память O(n·26 + n).
 * - **Верификация:** скомпилировал javac и прогнал: примеры 1–3 дали 23, 27, 0 (ожидаемому совпадает); плюс 20 000 случайных тестов (случайные слова ≤6, до 10 букв, случайные очки 0..10) — сравнение с независимым брутфорсом полного перебора всех 2^n подмножеств: **0 расхождений**.
 * - **Подглядывал:** нет, реализация каноническая (перебор подмножеств с возвратом по счётчикам букв).
 */
