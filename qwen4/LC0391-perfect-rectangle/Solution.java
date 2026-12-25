/*
 * Alternative solution by qwen4-multilingual (LeetCode 391. perfect-rectangle).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d56a61d28ffewkt3Mkj4RPnf2b (LC391 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    // LeetCode 391. Perfect Rectangle (Идеальный прямоугольник)
    //
    // Идея: подсчёт углов + проверка площади.
    //  1) Считаем ВСЕ 4N углов в HashMap.
    //  2) Ровно 4 углов должны встретиться по РАЗу — это углы ограничивающего
    //     прямоугольника (minX,minY)-(maxX,maxY).
    //  3) Каждый ОСТАЛЬНОЙ угол должен встретиться РОВНО 2 раза: внутренние
    //     рёбра двух соседей «взаимно уничтожаются».
    //     - Если угол встречается 3+ раз — это T-стык (или наложение) -> false.
    //     - Если «дыра» (пустота внутри) — её углы будут по 1 разу ->
    //       проверка «все остальные == 2» её ловит.
    //  4) Суммарная площадь маленьких == площади ограничивающего
    //     (страховка от наложений/неполного покрытия).
    //
    // Сложность: время O(n) (в среднем, из-за HashMap), память O(n).
    public boolean isRectangleCover(int[][] rectangles) {
        if (rectangles == null || rectangles.length == 0) return false;

        Map<String, Integer> count = new HashMap<>();
        long area = 0;
        int minX = Integer.MAX_VALUE, minY = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE, maxY = Integer.MIN_VALUE;

        for (int[] r : rectangles) {
            int x1 = r[0], y1 = r[1], x2 = r[2], y2 = r[3];
            // защита от вырожденных/некорректных прямоугольников
            if (x1 >= x2 || y1 >= y2) return false;
            area += (long) (x2 - x1) * (y2 - y1);
            minX = Math.min(minX, x1);
            minY = Math.min(minY, y1);
            maxX = Math.max(maxX, x2);
            maxY = Math.max(maxY, y2);
            // добавляем все 4 угла каждого прямоугольника
            add(count, x1, y1);
            add(count, x1, y2);
            add(count, x2, y1);
            add(count, x2, y2);
        }

        // 1) Ровно 4 угла ограничивающего прямоугольника должны быть по 1 разу.
        String[] corners = {
            minX + "," + minY,
            minX + "," + maxY,
            maxX + "," + minY,
            maxX + "," + maxY
        };
        int once = 0;
        for (String c : corners) {
            Integer v = count.get(c);
            if (v == null || v != 1) return false;
            once++;
        }

        // 2) Все остальные углы должны встречаться РОВНО 2 раза.
        for (Map.Entry<String, Integer> e : count.entrySet()) {
            int v = e.getValue();
            if (v != 1 && v != 2) return false; // 3+ раз -> T-стык/наложение
            if (v == 1) once++;                  // лишний угол по 1 разу -> дыра
        }
        if (once != 4) return false;

        // 3) Совпадение суммарной площади с площадью ограничивающего.
        long totalArea = (long) (maxX - minX) * (maxY - minY);
        return area == totalArea;
    }

    private void add(Map<String, Integer> m, int x, int y) {
        m.merge(x + "," + y, 1, Integer::sum);
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Резюме (по-русски):
 * - Подход: классический «corner counting + area» — считаем частоты всех 4N углов; ровно 4 (углы баундинг-бокса) должны быть по 1 разу, остальные строго по 2; плюс совпадение суммарной площади с площадью ограничивающего прямоугольника.
 * - Это ловит и наложения (площадь больше / углы 3+), и дыры (углы дыры по 1 разу), и неполное покрытие.
 * - Сложность: время O(n) в среднем (HashMap), память O(n).
 * - Teknika известная и стандартная для этой задачи; я её применил, не подглядывая в решения.
 */
