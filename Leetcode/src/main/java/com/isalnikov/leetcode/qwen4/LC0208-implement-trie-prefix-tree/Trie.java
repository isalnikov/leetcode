/*
 * Alternative solution by qwen4-multilingual (LeetCode 208. implement-trie-prefix-tree).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d771f18a2ffeyTFS4gEytEGT1o (LC208 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

/*
 * LeetCode 208 — Implement Trie (Prefix Tree).
 *
 * Идея (инсайт): префиксы — это пути в дереве. Each node хранит массив
 * children[26] (дуги по буквам 'a'..'z') и флаг isEnd — «заканчивается ли здесь слово».
 * Вставка спускается/создаёт узлы; поиск — спуск + проверка isEnd;
 * startsWith — только спуск без проверки isEnd.
 *
 * Сложность: O(L) на операцию (L — длина слова/префикса), память O(N * 26 * L) в худшем случае.
 */
class Trie {
    private static final int ALPHABET = 26;
    private final Trie[] children = new Trie[ALPHABET]; // дуги: 0 => 'a', 25 => 'z'
    private boolean isEnd; // true, если слово заканчивается в этом узле

    public Trie() {
    }

    // Спуск с созданием узлов; в конце ставим флаг окончания слова.
    public void insert(String word) {
        Trie cur = this;
        for (int i = 0; i < word.length(); i++) {
            int c = word.charAt(i) - 'a';
            if (cur.children[c] == null) {
                cur.children[c] = new Trie();
            }
            cur = cur.children[c];
        }
        cur.isEnd = true;
    }

    // Точный поиск: спускаемся по всем буквам; успех только если узлы есть И isEnd=true.
    public boolean search(String word) {
        Trie node = walk(word);
        return node != null && node.isEnd;
    }

    // Префикс: достаточно спуска — если дошли до конца префикса, он существует.
    public boolean startsWith(String prefix) {
        return walk(prefix) != null;
    }

    // Общий спуск: возвращает узел на конце пути или null, если пути нет.
    private Trie walk(String s) {
        Trie cur = this;
        for (int i = 0; i < s.length(); i++) {
            cur = cur.children[s.charAt(i) - 'a'];
            if (cur == null) return null; // обрыв пути — слова/префикса нет
        }
        return cur;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Итог: классический Trie (бор) — классика, ничего не подглядывал.
 * Узел — массив children[26] + флаг isEnd; поиск префикса и слова переиспользуют общий спуск `walk`.
 * Сложность по времени — O(L) на вставку/поиск/префикс, где L ≤ 40; память — до 3000 * 40 узлов.
 * Подход выбран самый эффективный разумный для условия (без HashMap-ключей и срезки по байтам).
 */
