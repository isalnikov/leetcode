/*
 * Alternative solution by qwen4-multilingual (LeetCode 235. lowest-common-ancestor-of-a-binary-search-tree).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d76e8b4ebffe9xniWlschjl0IJ (LC235 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 235: найти наибольшего общего предка (LCA) двух узлов p и q в BST.
    // Идея (свойство BST): если оба узла меньше root.val — LCA слева,
    // если оба больше — LCA справа; иначе мы «разошлись» и текущий root — и есть LCA.
    // Итеративно: O(h) память, без рекурсии.
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        TreeNode node = root;
        while (node != null) {
            if (p.val < node.val && q.val < node.val) {
                node = node.left;          // оба меньше — идём влево
            } else if (p.val > node.val && q.val > node.val) {
                node = node.right;         // оба больше — идём вправо
            } else {
                return node;               // текущий узел — разделитель, он и есть LCA
            }
        }
        return null; // по условию p и q в дереве, сюда не доходим
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:**
 * - Классический спуск по BST: сравниваем значения p, q, q с текущим узлом и идём в нужную ветку; при «расхождении» возвращаем текущий узел.
 * - Сложность: время O(h), где h — высота дерева (в сбалансированном случае O(log n)), память O(1) — итеративно.
 * - Technique — стандартный/известный подход, ничего не подглядывал; рекурсия намеренно заменена циклом ради O(1) памяти.
 */
