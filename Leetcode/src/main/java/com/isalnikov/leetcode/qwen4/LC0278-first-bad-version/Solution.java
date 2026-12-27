/*
 * Alternative solution by qwen4-multilingual (LeetCode 278. first-bad-version).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d5793af75ffeonAYQac6C5Ay1y (LC278 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
public class Solution extends VersionControl {
    // Проблема: версии [1..n], все после первой "плохой" тоже плохи.
    // Найти первую плохую за минимум вызовов isBadVersion.
    //
    // Идея (бинарный поиск по монотонному предикату):
    // isBadVersion(mid) == true  => первая плохая <= mid  => hi = mid
    // isBadVersion(mid) == false => первая плохая  > mid  => lo = mid + 1
    // Когда lo == hi — это единственная кандидатная версия.
    //
    // Сложность: время O(log n), память O(1).
    public int firstBadVersion(int n) {
        int lo = 1, hi = n;
        while (lo < hi) {
            // (hi - lo) вместо hi + lo — защита от переполнения int
            int mid = lo + (hi - lo) / 2;
            if (isBadVersion(mid)) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Подход: классический бинарный поиск по монотонному булеву предикату (шаблон "найти первую истинную позицию"), известный техника — не подглядывал.
 * Время O(log n), память O(1).
 * Ключевой нюанс — вычисление mid как `lo + (hi - lo) / 2` для защиты от переполнения.
 */
