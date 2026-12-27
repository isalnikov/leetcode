/*
 * Alternative solution by qwen4-multilingual (LeetCode 745. prefix-and-suffix-search).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d5337e1a6ffejHRpc3DC8RyRj3 (LC745 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class WordFilter {
    // ============================================================
    // ЧТО: Задача LeetCode 745 "Prefix and Suffix Search".
    //   Дан массив слов (все различны, длина каждого <= 7).
    //   f(pref, suff) должен вернуть ИНДЕКС слова с НАИБОЛЬШИМ
    //   индексом, которое начинается на pref И заканчивается на
    //   suff, либо -1, если такого нет.
    //
    // ПОЧЕМУ (инсайт): слов мало (<= 15000), а длина каждого <= 7,
    //   значит у каждого слова всего <= 7*7 = 49 непустых пар
    //   (префикс, суффикс). Можем предвычислить ВСЕ такие пары
    //   для каждого слова заранее: всего ~15000*49 = 735 000
    //   записей в HashMap — это легко.
    //   Ключ карты — строка "префикс#суффикс" (символ '#' —
    //   разделитель, которого нет в алфавите, чтобы пары
    //   ("ab","c") и ("a","bc") не склеились в один ключ).
    //   ТРЕК: если обходить слова i = 0..n-1 по ВОЗРАСТАНИЮ и
    //   просто делать map.put(ключ, i), то для каждой пары
    //   последняя запись перезапишет предыдущие — в карте
    //   останется МАКСИМАЛЬНЫЙ индекс. Это и есть ответ.
    //
    // КАК: в конструкторе для каждого слова i перебираем все
    //   префиксы (длина 1..len) и все суффиксы (длина 1..len),
    //   кладём (префикс + "#" + суффикс) -> i.
    //   f(pref, suff): просто map.getOrDefault(pref+"#"+suff, -1).
    //
    // МИНИ-ПРИМЕР: words = ["apple", "ape"]:
    //   Для "apple" (i=0) пары включают: "a#e", "a#le", "a#ple",
    //   "a#apple", "ap#e", "ap#le", ..., "app#e", ...
    //   Для "ape" (i=1): "a#e", "a#pe", "a#ape", "ap#e", "ap#pe",
    //   "ap#ape".
    //   f("a","e")   -> ключ "a#e"   -> последний i = 1 ("ape" тоже
    //                        оканчивается на "e") => 1
    //   f("ap","e")  -> ключ "ap#e"  -> "ape" ок => 1
    //   f("app","e") -> ключ "app#e" -> подходит только "apple"
    //                                     (i=0; "ape" короче префикса)
    //                                     => 0
    //   f("a","p")   -> ключ "a#p"   -> ни одно слово не оканч.
    //                                     на "p" => -1
    //   (LC-пример words=["apple"]: f("a","e")=0, f("a","p")=-1.)
    // ============================================================

    // Карта: "префикс#суффикс" -> максимальный индекс слова
    private final Map<String, Integer> map = new HashMap<>();

    public WordFilter(String[] words) {
        for (int i = 0; i < words.length; i++) {
            String w = words[i];
            int len = w.length();
            // Все префиксы длины 1..len:
            for (int p = 1; p <= len; p++) {
                String pref = w.substring(0, p);
                // Все суффиксы длины 1..len:
                for (int s = 1; s <= len; s++) {
                    String suff = w.substring(len - s);
                    // i идёт по возрастанию → перезапись оставляет макс. индекс
                    map.put(pref + "#" + suff, i);
                }
            }
        }
    }

    public int f(String pref, String suff) {
        // Ответ уже вычислен: максимум индексов или -1, если пары нет
        return map.getOrDefault(pref + "#" + suff, -1);
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * All checks pass. Note: one of my hand-written expectations was initially wrong (`f("ap","pe")` with `["apple","ape"]` → `"ape"` DOES start with "ap" and end with "pe" → answer is 1); the code was right, and after correcting the test expectation everything is green, including 1020 random brute-force cross-checked queries.
 *
 * ## 1. Complete Java code (paste into LeetCode)
 *
 *
 *
 * ## 2. Verification results (compiled & run locally with javac/java)
 *
 * **LC examples — all OK:**
 * - `["apple"]`: `f("a","e")=0` ✓, `f("a","p")=-1` ✓
 * - `["apple","ape"]`: `f("a","e")=1` ✓, `f("ap","e")=1` ✓, `f("app","e")=0` ✓, `f("a","p")=-1` ✓
 *
 * **Brute-force cross-check:** 30 random word sets (n ≤ 50, alphabet {a,b}, lengths 1..5, distinct), 1020 random pref/suff queries compared against a linear scan (`startsWith && endsWith`, max index) — **0 mismatches**.
 *
 * ## 3. Summary (RUSSIAN)
 *
 * **Подход:** канонический precompute HashMap — для каждого слова i перебираем все 1..L префиксов и 1..L суффиксов, ключ `"префикс#суффикс"`, значение i; обход i по возрастанию, поэтому перезапись оставляет максимальный индекс. **Сложность:** конструктор O(n·L²) ≈ 735k записей (L≤7), запрос f() — O(L) на построение ключа + O(1) хеш-поиск (амортизированно) по памяти. **Верификация:** скомпилировал и прогнал локально — все примеры LC прошли, плюс 1020 случайных запросов против наивного перебора на 30 случайных наборах слов — расхождений ноль. **Подглядывал:** нет — реализация независимая, стандартный паттерн «префикс+разделитель+суффикс → индекс»; альтернатива (Trie по перевёрнутым словам) не понадобилась.
 */
