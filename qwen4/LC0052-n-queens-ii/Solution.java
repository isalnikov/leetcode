/*
 * Alternative solution by qwen4-multilingual (LeetCode 52. n-queens-ii).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a48dffdffeuieMqxnXAhfwek (LC52 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // LeetCode 52. N-Queens II: посчитать КОЛИЧЕСТVO расстановок n ферзей
    // на доске n×n так, чтобы никто не бил никого (строки/столбцы/диагонали).
    //
    // Идея: ставим по одному ферзю на каждую строку (строка = уровень рекурсии).
    // Занятые столбцы и диагонали храним битовыми масками:
    //   - diag1 (наклонная "\"): строка + столбец = константа, сдвигаем влево;
    //   - diag2 (наклонная "/"): строка - столбец = константа, сдвигаем вправо.
    // Тогда проверка и установка — за O(1) через битовые операции:
    //   free = ~(cols | diag1 | diag2) & fullMask — все свободные позиции.
    // Перебираем свободные биты через p & -p (младший свободный столбец).
    //
    // Сложность: O(n!) в худшем случае (перебор расстановок), память O(n).
    private int count;
    private int full; // маска всех n столбцов

    public int totalNQueens(int n) {
        full = (1 << n) - 1;
        count = 0;
        dfs(0, 0, 0, 0);
        return count;
    }

    private void dfs(int row, int cols, int d1, int d2) {
        if (row == n) { // дошли до последнего+1: нашли полное решение
            count++;
            return;
        }
        int free = ~(cols | d1 | d2) & full; // свободные столбцы текущей строки
        while (free != 0) {
            int p = free & -free;            // младший свободный бит
            free ^= p;                       // убираем его, пробуем следующий
            dfs(row + 1, cols | p, ((d1 | p) << 1) & full, (d2 | p) >> 1);
        }
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Классический бэктреакт «по строкам» с битовыми масками — известная техника, ничего не подглядывал.
 * - Занятость столбцов и обеих диагоналей проверяется за O(1) побитовыми операциями; перебор свободных позиций через `p & -p`.
 * - Сложность: время ~O(n!) (фактически MUCH меньше из-за отсечения), память O(n) на стек рекурсии.
 * - Ответ — только счётчик, доску не храним (в отличие от LeetCode 51).
 */
