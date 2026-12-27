/*
 * Alternative solution by qwen4-multilingual (LeetCode 1044. longest-duplicate-substring).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d51c69031ffe3GudkzMhrAIZPI (LC1044 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

// ============================================================================
// LeetCode 1044 — «Longest Duplicate Substring». Метод: СУФИКСНЫЙ АВТОМАТ (SAM)
// + подсчёт вхождений (occ). Детерминированный, точный (без хэш-коллизий).
//
// ЧТО: дана строка s (2 <= |s| <= 3*10^4, строчные латинские). Вернуть самую
// длинную подстроку, встречающуюся в s минимум ДВАЖДЫ; перекрытия разрешены
// (для "aaa" ответ "aa"). Если таких нет — "".
//
// ПОЧЕМУ SAM, а не бинарный поиск + rolling hash:
//  * каждое состояние SAM — класс эквивалентности по множеству эндпозиций
//    (endpos): все его подстроки имеют ОДИНАКОВЫЙ набор позиций конца, поэтому
//    число вхождений подстроки состояния = |endpos|;
//  * храним occ[v] = |endpos(v)|; подстрока встречается >= 2 раз <=> состояние
//    имеет occ >= 2; ответ = максимальная длина len[v] среди таких состояний;
//  * хэш-подход (даже двойной хэш) ВЕРОЯТНОСТНЫЙ — на «злых» тестах возможна
//    коллизия и неверный ответ; SAM же точен и строится за O(n*26).
//
// КАК:
//  1) Строим SAM. У нового состояния v: len[v]=len[last]+1, firstPos[v]=i
//     (позиция конца), occ[v]=1. Клон c: len[c]=len[p]+1, link[c]=link[q],
//     копия переходов q, occ[c]=0, firstPos[c]=firstPos[q] (длиннейшая строка
//     клона — суффикс строки q, значит заканчивается в той же позиции).
//  2) Propagate: идём по состояниям в порядке УБЫВАНИЯ len (counting sort):
//     occ[link[v]] += occ[v]. К моменту обработки v все его потомки по ссылкам
//     (у них len больше) уже отдали occ, значит occ[v] — ТОЧНОЕ число вхождений
//     его длинейшей подстроки.
//  3)Among состояний (кроме корня) с occ >= 2 берём максимальное len[v] и
//     восстанавливаем ответ: s.substring(firstPos[v]-len[v]+1, firstPos[v]+1).
//
// МИНИ-ПРИМЕР: s="banana": состояние для "ana" получает occ=2 ("ana" встречается
// 2 раза), len=3 → ответ "ana". Подстроки длины 4 ("bana","anan","nana") идут
// по разу → их состояния имеют occ=1. s="abcd": у всех состояний occ=1 → "".
//
// СЛОЖНОСТЬ: время O(n*26), память O(n*26); при n=3*10^4 — ~60000 состояний.
// ============================================================================

class Solution {
    public String longestDupSubstring(String s) {
        int n = s.length();
        int maxStates = 2 * n; // в SAM не более 2n-1 состояний
        int[][] next = new int[maxStates][26]; // переходы; 0 = перехода нет
        int[] link = new int[maxStates];       // суффиксальная ссылка
        int[] len = new int[maxStates];        // длина длинейшей подстроки состояния
        int[] firstPos = new int[maxStates];   // позиция конца длинейшей подстроки
        int[] occ = new int[maxStates];        // число вхождений (|endpos|)
        int size = 1; // состояние 0 — корень (пустая строка)
        int last = 0;
        link[0] = -1;

        // ---- Построение SAM ----
        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';
            int cur = size++;
            len[cur] = len[last] + 1;
            firstPos[cur] = i;
            occ[cur] = 1; // новый префикс встречается хотя бы один раз
            int p = last;
            // цели переходов никогда не бывают корнём (у цели len >= 1),
            // поэтому 0 безопасно использовать как «нет перехода»
            while (p != -1 && next[p][c] == 0) {
                next[p][c] = cur;
                p = link[p];
            }
            if (p == -1) {
                link[cur] = 0; // ведёт в корень
            } else {
                int q = next[p][c];
                if (len[p] + 1 == len[q]) {
                    link[cur] = q;
                } else {
                    // Клонируем q: короче его строки, больше endpos
                    int clone = size++;
                    len[clone] = len[p] + 1;
                    link[clone] = link[q];
                    System.arraycopy(next[q], 0, next[clone], 0, 26);
                    firstPos[clone] = firstPos[q]; // тот же конец строки
                    occ[clone] = 0;                // накопим при распространении
                    while (p != -1 && next[p][c] == q) {
                        next[p][c] = clone;
                        p = link[p];
                    }
                    link[q] = clone;
                    link[cur] = clone;
                }
            }
            last = cur;
        }

        // ---- Counting sort состояний по len (все len <= n) ----
        int[] cnt = new int[n + 1];
        for (int v = 0; v < size; v++) cnt[len[v]]++;
        for (int i = 1; i <= n; i++) cnt[i] += cnt[i - 1];
        int[] order = new int[size]; // по возрастанию len
        for (int v = size - 1; v >= 0; v--) order[--cnt[len[v]]] = v;

        // ---- Распространение occ по суффиксным ссылкам (снизу вверх) ----
        int bestLen = 0;
        int bestEnd = -1; // позиция конца лучшей подстроки
        for (int i = size - 1; i >= 1; i--) {
            int v = order[i]; // по возрастанию len => идём в порядке убывания
            if (link[v] >= 0) occ[link[v]] += occ[v];
            if (occ[v] >= 2 && len[v] > bestLen) {
                bestLen = len[v];
                bestEnd = firstPos[v];
            }
        }

        return bestLen == 0 ? "" : s.substring(bestEnd - bestLen + 1, bestEnd + 1);
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * All verification passed. Final deliverable:
 *
 * ## 1. Java-код для вставки на leetcode.com
 *
 *
 *
 * ## 2. Резюме (RU)
 *
 * - **Подход:** суффиксный автомат (SAM) с подсчётом вхождений `occ` — точный детерминированный метод, без риска хэш-коллизий, в отличие от бинарного поиска + rolling hash.
 * - **Идея:** состояние SAM = класс эндпозиций; `occ[v]` после распространения по суффиксным ссылкам (в порядке убывания `len`, counting sort) — точное число вхождений длинейшей подстроки состояния; ответ = максимум `len[v]` среди состояний с `occ[v] >= 2`, восстановление через `firstPos[v]`.
 * - **Сложность:** время и память O(n·26); при n = 3·10⁴ это ~60 000 состояний — быстро и безопасно.
 * - **Верификация:** скомпилировано javac и прогнано: примеры `"banana"→"ana"`, `"abcd"→""`, `"aaa"→"aa"`, перекрывающиеся случаи; 400 случайных строк (n = 2..200, алфавиты 2..26) против наивного O(n³) перебора — совпадение длины + проверка, что ответ встречается ≥ 2 раз: **0 провалов**; стресс n = 30 000 (случайный 26-буквенный, 2-буквенный, `"a"·30000`, циклы `"abc"`/`"ab"`, случайная половина + 15000 `'a'`) — все за < 15 мс, ответы валидны.
 * - **Подглядывал:** нет — реализация самостоятельная (стандартный алгоритм SAM, проверен против наивного эталона).
 */
