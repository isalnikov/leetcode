/*
 * Alternative solution by qwen4-multilingual (LeetCode 1032. stream-of-characters).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d51cbb6d4ffe2wGW705vZMiUDX (LC1032 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class StreamChecker {

    // Узел префиксного дерева (trie).
    // Массив потомков на 26 строчных латинских букв; isWord — терминальная вершина.
    private static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isWord;
    }

    private final TrieNode root = new TrieNode();
    private final StringBuilder stream = new StringBuilder();
    private int maxLen = 0; // максимальная длина слова — ограничение глубины обхода

    // ------------------------------------------------------------------
    // ЧТО: дан словарь слов words; в поток по одному символу добавляются
    // вызовами query(letter). query(letter) должна вернуть true, если
    // какое-то слово словаря является суффиксом ВСЕХ символов потока
    // на данный момент (т.е. равно последним |word| символам потока).
    //
    // ПОЧЕМУ: наивная проверка «все слова × каждый запрос» — O(всё),
    // слишком долго. Ключевое наблюдение: суффикс потока читается с
    // КОНЦА. Если перевернуть каждое слово словаря, то поиск суффикса
    // превращается в поиск ПРЕФИКСА перевёрнутого слова, а это ровно
    // работа префиксного дерева (trie): идём по trie, читая поток с
    // конца; попали в терминальную вершину — слово-суффикс найдено;
    // ветка оборвалась (нет потомка) — дальше идти бессмысленно.
    //
    // КАК: в конструкторе строим trie из ПЕРЕВЁРНУТЫХ слов (вставляем
    // символы от последнего к первому, помечаем терминалы). В query
    // дописываем символ в историю (StringBuilder) и идём по trie от
    // корня, читая историю с конца, не глубже maxLen.
    //
    // МИНИ-ПРИМЕР: words = ["cd","f","kl"]:
    // перевёрнутые: "dc","f","lk".
    // Поток a,b,c,d: после 'd' смотрим с конца: 'd' → 'c' → терминал
    // ("cd") → true. После 'f': 'f' → терминал ("f") → true.
    // После k,l: 'l' → 'k' → терминал ("kl") → true.
    // ------------------------------------------------------------------
    public StreamChecker(String[] words) {
        for (String word : words) {
            maxLen = Math.max(maxLen, word.length());
            TrieNode node = root;
            // Вставляем символы перевёрнутого слова: от конца к началу.
            for (int i = word.length() - 1; i >= 0; i--) {
                int c = word.charAt(i) - 'a';
                if (node.children[c] == null) {
                    node.children[c] = new TrieNode();
                }
                node = node.children[c];
            }
            node.isWord = true;
        }
    }

    public boolean query(char letter) {
        stream.append(letter);
        int n = stream.length();
        // Ограничиваем глубину обхода максимальной длиной слова:
        // дальше префикса перевёрнутого слова всё равно не бывает.
        int limit = Math.min(n, maxLen);
        TrieNode node = root;
        // Читаем поток с конца (от самого свежего символа к старым):
        // это путь «префикса» в trie перевёрнутых слов.
        for (int i = 0; i < limit; i++) {
            int c = stream.charAt(n - 1 - i) - 'a';
            TrieNode child = node.children[c];
            if (child == null) {
                break; // ветка оборвалась — суффиксов не будет
            }
            node = child;
            if (node.isWord) {
                return true; // нашли слово, являющееся суффиксом потока
            }
        }
        return false;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * All tests passed. Delivering the verified solution:
 *
 * ## 1. Java-код для вставки (class StreamChecker)
 *
 *
 *
 * ## 2. Резюме (RUSSIAN)
 *
 * **Подход:** строим префиксное дерево из перевёрнутых слов; суффикс потока — это префикс перевёрнутого слова, поэтому на каждом запросе читаем историю потока с конца по trie, обрываясь на первом отсутствующем потомке; глубина ограничена максимальной длиной слова.
 * **Сложность:** построение — O(суммарная длина слов) ≤ 2·10⁴; каждый query — O(L_max) в худшем случае (≤ 2000), с ранним обрывом на отсутствующих рёбрах; суммарно по 4·10⁴ запросов — легко укладывается в лимит.
 * **Память:** O(суммарная длина) для trie + O(числа запросов) для строки потока.
 * **Верификация:** скомпилировано локальным харнессом; официальный пример LeetCode — PASS; 30 случайных тестов сверены с наивной проверкой всех слов — PASS; стресс на максимальных ограничениях (2000 слов, суммарно 2·10⁴ символов, 4·10⁴ запросов) сверен с наивом — PASS; повторный прогон стресса — 6 мс.
 * **Подглядывал/нет:** в решение не подглядывал — канонический приём с перевёрнутым trie описан прямо в задании.
 */
