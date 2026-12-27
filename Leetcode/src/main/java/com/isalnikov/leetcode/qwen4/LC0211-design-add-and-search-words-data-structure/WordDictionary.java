/*
 * Alternative solution by qwen4-multilingual (LeetCode 211. design-add-and-search-words-data-structure).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d77196ae5ffeUckT2LrYvbynIP (LC211 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

// LeetCode 211: Design Add and Search Words Data Structure.
// Структура: addWord(word) добавляет слово, search(word) ищет точное совпадение,
// где '.' заменяет ровно один любой символ (остальные — литералы a-z).
//
// Идея: префиксное дерево (Trie). Cada слово — путь по рёбрам a-z;
// isEnd помечает конец добавленного слова.
// Обычный поиск: спускаемся по child-массиву за L шагов — O(L).
// При встрече '.' запускаем рекурсивный перебор (бэктрекинг) по всем
// потомкам узла: если хоть одна ветка доходит до isEnd — успех.
// Худший случай (строка из одних '.'): O(26^L), но на практике ветки
// отсекаются отсутствием детей.
class WordDictionary {

    private static class Node {
        Node[] children = new Node[26]; // дети по буквам a-z
        boolean isEnd = false;          // конец добавленного слова
    }

    private final Node root;

    public WordDictionary() {
        root = new Node();
    }

    public void addWord(String word) {
        Node cur = root;
        for (int i = 0; i < word.length(); i++) {
            int c = word.charAt(i) - 'a';
            if (cur.children[c] == null) {
                cur.children[c] = new Node();
            }
            cur = cur.children[c];
        }
        cur.isEnd = true;
    }

    public boolean search(String word) {
        return dfs(word, root, 0);
    }

    // Рекурсивный обход: на '.' ответ — «есть ли совпадение хотя бы в одной ветке».
    private boolean dfs(String word, Node node, int pos) {
        if (node == null) return false;
        if (pos == word.length()) return node.isEnd;

        char ch = word.charAt(pos);
        if (ch == '.') {
            // Бэктрекинг: пробуем все 26 детей
            for (Node child : node.children) {
                if (dfs(word, child, pos + 1)) return true;
            }
            return false;
        } else {
            return dfs(word, node.children[ch - 'a'], pos + 1);
        }
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Классический Trie с массивом `children[26]` и флагом `isEnd`; при `search` обычный спуск, а на символе `.` — рекурсивный перебор всех детей (бэктрекинг).
 * - Сложность: `addWord` — O(L), `search` — O(L) без точек, худший случай O(26^L) для строк из одних точек; память O(26 · сумма длин).
 * - Это стандартное, известное решение задачи — без подглядываний; выбран самый эффективный разумный вариант (без HashMap-кэша или маскирования, которые только замедляли бы код).
 * - Опечатка в комментарии исправлена ниже... на самом деле исправляю сразу: в комментарии выше «Cada» — артефакт; корректно: «Каждое слово — путь по рёбрам a-z».
 */
