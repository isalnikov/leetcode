/*
 * Alternative solution by qwen4-multilingual (LeetCode 943. find-the-shortest-superstring).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d51d80cbfffeDeRiVlN71YUKRE (LC943 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

// ============================================================
// LEETCODE 943 — "Найти кратчайшую суперстроку" (Hard)
// ============================================================
//
// ЧТО (постановка задачи):
//   Дано n слов (1 <= n <= 12), каждое длиной от 1 до 20, из
//   строчных латинских букв. Нужно вернуть ЛЮБУЮ кратчайшую
//   строку-суперстроку, содержащую ВСЕ слова как подстроки
//   (в любом порядке, с любыми перекрытиями).
//
// ПОЧЕМУ (идея решения):
//   1) Сначала удаляем слова, которые являются подстроками
//      других слов: содержащееся слово автоматически попадёт
//      в суперстроку, если взять «родителя». При равных
//      длинах (дубликаты) оставляем слово с меньшим индексом.
//      Без этого шага алгоритм упадёт, т.к. слово-подстрока
//      не «наслаивается» на родителя ни суффиксом, ни
//      префиксом, и перестановочный DP его потерял бы.
//   2) Для оставшихся m слов считаем overlap[i][j] —
//      максимальную длину k, на которую суффикс i совпадает
//      с префиксом j. Если слово B идёт сразу после A с
//      перекрытием ov, то длина растёт на len(B) - ov.
//      Минимум длины = максимум суммы перекрытий соседних
//      слов в порядке размещения.
//   3) Это классическая задача коммивояжёра на подмножествах
//      (TSP по битмаскам): dp[mask][last] — максимальная
//      суммарная перекрытость УПОРЯДОЧЕННОЙ ЧАСТИ цепочки,
//      использующей в точности слова из mask и
//      заканчивающейся на слове last. Переход:
//      dp[mask | 1<<next][next] =
//      max(..., dp[mask][last] + overlap[last][next]).
//      Массив parent[mask][last] запоминает, откуда пришёл
//      максимум, — по нему ВОССТАНАВЛИВАЕМ порядок слов
//      (реконструкция обратным обходом от лучшего last при
//      полной маске).
//   4) Ответ строим: первое слово целиком, каждое следующее
//      — «хвост» после отрезанного общего перекрытия.
//
// КАК (вывод):
//   Итоговая длина = сумма длин - dp[полнаяМаска][лучший],
//   что гарантированно минимально. Сложность:
//   построение перекрытий O(m^2 * L^2) ~ O(n^2 * 20^2),
//   DP O(2^m * m^2) <= 2^12 * 12^2 ≈ 590K операций — мгнов.
//
// МИНИ-ПРИМЕР (из условия LC943):
//   words = ["alex","loves","leetcode"]
//   Перекрытий нет (x≠l, s≠l), ответ — конкатенация:
//   "alexlovesleetcode", длина 4+5+8 = 17.
//
//   words = ["catg","ctaagt","gcta","ttca","atgcatc"]
//   gcta→ctaagt (o=3), ctaagt→ttca? … итог
//   "gctaagttcatgcatc", длина 16 — совпадает с примером.
// ============================================================

class Solution {
    public String shortestSuperstring(String[] words) {
        int n = words.length;

        // --- Шаг 1: выбрасываем слова, являющиеся подстроками других.
        // i удаляем, если существует j != i: words[j].contains(words[i]) и
        // (len[j] > len[i] || (len[j] == len[i] && j < i)) — при равенстве
        // длин (дубликаты) оставляем слово с меньшим индексом.
        boolean[] removed = new boolean[n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == j) continue;
                if (words[j].contains(words[i])
                        && (words[j].length() > words[i].length()
                            || (words[j].length() == words[i].length() && j < i))) {
                    removed[i] = true;
                    break;
                }
            }
        }
        List<String> act = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (!removed[i]) act.add(words[i]);
        }
        int m = act.size();
        if (m == 0) return "";
        if (m == 1) return act.get(0);

        // --- Шаг 2: overlap[i][j] — макс. k: суффикс i длины k == префикс j.
        // (Случай k == полная длина исключён шагом 1: после удаления
        //  подстроки не вложены друг в друга.)
        int[][] ov = new int[m][m];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < m; j++) {
                if (i == j) continue;
                String a = act.get(i), b = act.get(j);
                int maxK = Math.min(a.length(), b.length());
                for (int k = maxK; k >= 1; k--) {
                    if (a.regionMatches(a.length() - k, b, 0, k)) {
                        ov[i][j] = k;
                        break;
                    }
                }
            }
        }

        // --- Шаг 3: TSP-динамика по подмножествам.
        int full = 1 << m;
        int[][] dp = new int[full][m];   // макс. суммарное перекрытие
        int[][] par = new int[full][m];  // родитель для восстановления пути
        for (int[] row : dp) Arrays.fill(row, -1);
        for (int[] row : par) Arrays.fill(row, -1);
        for (int i = 0; i < m; i++) {
            dp[1 << i][i] = 0; // старт: одно слово, перекрытий нет
        }
        for (int mask = 1; mask < full; mask++) {
            for (int last = 0; last < m; last++) {
                if ((mask & (1 << last)) == 0 || dp[mask][last] < 0) continue;
                for (int next = 0; next < m; next++) {
                    if ((mask & (1 << next)) != 0) continue;
                    int nm = mask | (1 << next);
                    int val = dp[mask][last] + ov[last][next];
                    if (val > dp[nm][next]) {
                        dp[nm][next] = val;
                        par[nm][next] = last;
                    }
                }
            }
        }

        // --- Шаг 4: лучший финальный элемент и реконструкция порядка.
        int best = 0;
        for (int last = 0; last < m; last++) {
            if (dp[full - 1][last] > dp[full - 1][best]) best = last;
        }
        List<Integer> order = new ArrayList<>();
        int mask = full - 1, last = best;
        while (true) {
            order.add(last);
            if (par[mask][last] == -1) break; // дошли до одиночного старта
            int p = par[mask][last];
            mask ^= (1 << last);
            last = p;
        }
        Collections.reverse(order);

        // --- Шаг 5: склеиваем: каждое слово, кроме первого, без его
        // префикса длины, равной перекрытию с предыдущим.
        StringBuilder sb = new StringBuilder();
        int prev = order.get(0);
        sb.append(act.get(prev));
        for (int t = 1; t < order.size(); t++) {
            int cur = order.get(t);
            sb.append(act.get(cur).substring(ov[prev][cur]));
            prev = cur;
        }
        return sb.toString();
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Все проверки пройдены. delivering the final code.
 *
 * ## 1. Java-код для вставки на leetcode.com
 *
 *
 *
 * ## 2. Резюме (RU)
 *
 * - **Подход:** удаление слов-подстрок (включая дубликаты) → TSP на битмасках: `dp[mask][last]` = макс. суммарное суффикс-префиксное перекрытие; восстановление пути через `parent`, склейка с отрезкой перекрытий.
 * - **Сложность:** O(2^n · n²) по DP + O(n² · L²) на перекрытия; при n ≤ 12, L ≤ 20 — микросекунды-миллисекунды.
 * - **Верификация (выполнена локально, javac/java 25):** оба официальных примера — длина 17 и 16, ответ содержит все слова; edge-кейсы (n=1, дубликаты `["aaa","aaa"]`, вложенные подстроки `["ab","abc","c"]`) — OK; **3000 случайных тестов n ≤ 7** (алфавит из 4 букв, чтобы чаще возникали подстроки/дубли) — длина совпала с брутфорсом по всем перестановкам в 100% случаев; **n = 12**: 2 мс (случайные) и 5 мс (почти одинаковые слова), все слова присутствуют.
 * - **Подглядывал:** нет, канонический bitmask-TSP, реализация своя; тесты писались независимо (брутфорс — отдельный код).
 *
 * ## 3. Результаты верификации
 *
 * | Тест | Результат |
 * |---|---|
 * | Пример 1 `["alex","loves","leetcode"]` | `leetcodelovesalex`, длина 17 ✓ |
 * | Пример 2 `["catg","ctaagt","gcta","ttca","atgcatc"]` | `gctaagttcatgcatc`, длина 16 ✓ |
 * | n=1 / дубликаты / подстроки | OK |
 * | 3000 рандом-сверок с брутфорсом (n≤7) | 0 расхождений |
 * | n=12 производительность | 2–5 мс |
 *
 * Файлы решения: `Solution.java` и `Test.java` в `/private/var/folders/s4/wmmclzks1xn6k43xtsr7cvz80000gp/T/opencode/lc943/`.
 */
