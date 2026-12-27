/*
 * Alternative solution by qwen4-multilingual (LeetCode 108. convert-sorted-array-to-binary-search-tree).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d78698c72ffer9oNd4F9E85NKv (LC108 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 108: преобразовать отсортированный (строго возрастающий) массив
    // в высокосбалансированное бинарное дерево поиска (BST).
    //
    // Идея: в BST пороговое значение корня делит массив пополам:
    // левая половина < корень < правая. Берём средний индекс как корень —
    // тогда глубина обеих половин отличается не более чем на 1, и дерево
    // гарантированно сбалансировано. Рекурсивно строим левую и правую части.
    public TreeNode sortedArrayToBST(int[] nums) {
        return build(nums, 0, nums.length - 1);
    }

    private TreeNode build(int[] nums, int lo, int hi) {
        if (lo > hi) return null;          // пустой диапазон — нет узла
        int mid = lo + (hi - lo) / 2;      // середина = корень (без переполнения)
        TreeNode root = new TreeNode(nums[mid]);
        root.left = build(nums, lo, mid - 1);   // левая половина
        root.right = build(nums, mid + 1, hi);  // правая половина
        return root;
    }
}

// Сложность: время O(n) — каждый элемент посещается один раз;
// память O(log n) — рекурсия (глубина сбалансированного дерева), без учёта выхода.

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Подход: классический рекурсивный «середина как корень» — стандартный приём для задачи 108, без подглядываний.
 * Дерево сбалансировано по построению, т.к. среднее деление гарантирует разницу высот ≤ 1.
 * Время O(n), доп. память O(log n) на стек рекурсии.
 * Подсчёт `lo + (hi - lo) / 2` безопасен против переполнения, хотя при n ≤ 1e4 это не критично.
 */
