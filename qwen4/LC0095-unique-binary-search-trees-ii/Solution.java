/*
 * Alternative solution by qwen4-multilingual (LeetCode 95. unique-binary-search-trees-ii).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7898ebf1ffet3mzClf2yhiecp (LC95 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

// LeetCode 95. Unique Binary Search Trees II
// Задача: для n сформировать все структурно уникальные BST
// с узлами 1..n.
//
// Идея (рекурсивный перебор корня): для диапазона [lo, hi] каждый r
// может быть корнем; тогда левое поддерево — все BST диапазона [lo, r-1],
// правое — все BST диапазона [r+1, hi], и перемножаем их попарно.
//BST над-contiguous-диапазоном определяется только набором значений,
// поэтому результат build(lo, hi) одинаков для любого сдвига —
// мемоизация по (длина) не даёт ничего; рекурсия без мемоизации и есть
// оптимальный «дерево построения» по каталанову числу.
//
// Сложность: число результатов = C(n) (каталаново число), время и память
// O(n * C(n)) — каждый из C(n) ответов имеет O(n) узлов.
class Solution {
    public List<TreeNode> generateTrees(int n) {
        if (n <= 0) return new ArrayList<>();
        return build(1, n);
    }

    // Все BST с значениями из [lo, hi] (если lo > hi — пустое дерево)
    private List<TreeNode> build(int lo, int hi) {
        List<TreeNode> res = new ArrayList<>();
        if (lo > hi) {
            res.add(null); // пустое поддерево — нейтральный элемент
            return res;
        }
        for (int r = lo; r <= hi; r++) { // r — корень текущего поддерева
            for (TreeNode l : build(lo, r - 1)) {     // все левые поддерева
                for (TreeNode rr : build(r + 1, hi)) { // все правые поддерева
                    TreeNode root = new TreeNode(r);
                    root.left = l;
                    root.right = rr;
                    res.add(root);
                }
            }
        }
        return res;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Подход: чистая рекурсия `build(lo, hi)` — перебираем корень `r`, декартово произведение всех левых и правых BST.
 * - Мемоизация не нужна: результаты для разных диапазонов не переиспользуются (структуры привязаны к конкретным значениям узлов).
 * - Сложность: время/память `O(n · C(n))`, где `C(n)` — каталаново число (для n=8 это 1430 деревьев) — оптимально, т.к. нужно вывести все ответы.
 * - Это стандартная известная техника (каталановы деревья), без подглядываний.
 */
