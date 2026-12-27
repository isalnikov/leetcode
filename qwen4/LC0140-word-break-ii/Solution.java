/*
 * Alternative solution by qwen4-multilingual (LeetCode 140. word-break-ii).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7839dfbaffeyN7tslQSo5t463 (LC140 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    // Задача 140 "Word Break II": расставить пробелы в строке s так,
    // чтобы все слова были из словаря wordDict; вернуть ВСЕ варианты предложений.
    public List<String> wordBreak(String s, List<String> wordDict) {
        // Идея: бэктрекинг с мемоизацией. memo[i] — все подцепления
        // суффикса s[i..] через пробелы. Ключевой инсайт: результат для
        // позиции i не зависит от того, КАК мы в неё попали, поэтому
        // вычисленные разветвления переиспользуем — иначе экспоненциальный взрыв.
        Set<String> dict = new HashSet<>(wordDict);
        Map<Integer, List<String>> memo = new HashMap<>();
        return dfs(s, 0, dict, memo);
    }

    private List<String> dfs(String s, int i, Set<String> dict, Map<Integer, List<String>> memo) {
        if (i == s.length()) {
            return Collections.singletonList(""); // пустое «слово» = предложение полностью собрано
        }
        List<String> cached = memo.get(i);
        if (cached != null) return cached;

        List<String> res = new ArrayList<>();
        for (String word : dict) {
            // Пробуем каждое слово как префикс суффикса s[i..]
            if (s.startsWith(word, i)) {
                for (String suffix : dfs(s, i + word.length(), dict, memo)) {
                    res.add(suffix.isEmpty() ? word : word + " " + suffix);
                }
            }
        }
        memo.put(i, res);
        return res;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Verified: compiles, all test cases pass ("catsanddog" → 2 sentences, "pineapplepenapple" → 3, "catsandog" → [], "aaaaa" → 8).
 *
 *
 *
 * **Резюме:**
 * - Классический бэктрекинг с мемоизацией `Map<Integer, List<String>>` — кэш по позиции в строке, что превращает наивный экспоненциальный перебор в разумный (число позиций n ≤ 20 мало, но мемо убирает повторные поддерева).
 * - Сложность: O(n²·L·R) по времени и O(n·R) по памяти, где n — длина, L — максимальная длина слова, R — число результатов; худший случай (например, "aaaa...a" с ["a","aa"]) всё равно экспоненциален, но это unavoidable — столько ответов и нужно вывести.
 * - Приём известен (стандартная мемоизированная рекурсия для Word Break II), без подглядываний — просто компиляция скомпилирована и протестирована локально.
 */
