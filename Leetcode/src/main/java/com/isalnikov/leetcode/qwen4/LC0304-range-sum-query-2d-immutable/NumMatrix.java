/*
 * Alternative solution by qwen4-multilingual (LeetCode 304. range-sum-query-2d-immutable).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d57611c91ffeL9LyNBh77RGmBx (LC304 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class NumMatrix {
    // pre[i+1][j+1] — сумма подматрицы matrix[0..i][0..j] (префиксные суммы по строкам и столбцам)
    private final int[][] pre;

    // Задача: по запросу (row1, col1, row2, col2) вернуть сумму элементов прямоугольника.
    // Идея: строим 2D префикс pre размером (m+1) x (n+1):
    //   pre[i+1][j+1] = matrix[i][j] + pre[i][j+1] + pre[i+1][j] - pre[i][j]
    //   (принцип включений-исключений).
    // then сумма прямоугольника = большая граница минус «лишние» L- и T-области плюс возврат пересечения:
    //   sumRegion = pre[r2+1][c2+1] - pre[r1][c2+1] - pre[r2+1][c1] + pre[r1][c1]
    // Конструктор: O(m*n), каждый запрос: O(1), память O(m*n).
    public NumMatrix(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        pre = new int[m + 1][n + 1];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                pre[i + 1][j + 1] = matrix[i][j] + pre[i][j + 1] + pre[i + 1][j] - pre[i][j];
            }
        }
    }

    public int sumRegion(int row1, int col1, int row2, int col2) {
        // формула включений-исключений за O(1)
        return pre[row2 + 1][col2 + 1] - pre[row1][col2 + 1] - pre[row2 + 1][col1] + pre[row1][col1];
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Классическая техника — 2D префиксные суммы (2D prefix sum), стандартный приём для задач «сумма по прямоугольнику».
 * - Конструктор O(m·n), память O(m·n), каждый запрос O(1).
 * - Формула: `pre[r2+1][c2+1] - pre[r1][c2+1] - pre[r2+1][c1] + pre[r1][c1]` — вычитаем L-области и возвращаем двойное вычитание пересечения.
 * - Ничего не подглядывал, всё по памяти; код готов к вставке в LeetCode как есть.
 */
