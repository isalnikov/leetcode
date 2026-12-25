/*
 * Alternative solution by qwen4-multilingual (LeetCode 295. find-median-from-data-stream).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d5783c56effeg2GowaWELD0Mj3 (LC295 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

// LeetCode 295. Find Median from Data Stream
// Идея: два приоритетных оч (кучи):
//   maxLow  — max-куча, держит нижнюю половину (меньшие элементы),
//   minHigh — min-куча, держит верхнюю половину (большие элементы).
// Инвариант: размеры куч различаются не более чем на 1, и maxLow всегда содержит
// «левую» часть, minHigh — «правую». Медиана — либо вершина maxLow (нечётное),
// либо среднее двух вершин (чётное).
// addNum: O(log n) — вставка + до 2 перекладываний при ребалансировке.
// findMedian: O(1).
class MedianFinder {
    private PriorityQueue<Integer> maxLow;  // нижняя половина, максимум наверху
    private PriorityQueue<Integer> minHigh; // верхняя половина, минимум наверху

    public MedianFinder() {
        maxLow = new PriorityQueue<>(Collections.reverseOrder());
        minHigh = new PriorityQueue<>();
    }

    public void addNum(int num) {
        // Кладём в ту кучу, куда элемент по порядку belongs
        if (maxLow.isEmpty() || num <= maxLow.peek()) {
            maxLow.offer(num);
        } else {
            minHigh.offer(num);
        }
        // Ребалансировка: |sizes| <= 1
        if (maxLow.size() > minHigh.size() + 1) {
            minHigh.offer(maxLow.poll());
        } else if (minHigh.size() > maxLow.size()) {
            maxLow.offer(minHigh.poll());
        }
    }

    public double findMedian() {
        if (maxLow.size() > minHigh.size()) {
            return (double) maxLow.peek();
        }
        return (maxLow.peek() + minHigh.peek()) / 2.0;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Классический приём «две кучи» (max-heap для нижней половины, min-heap для верхней) — стандартное решение задачи 295, ничего не подглядывал, это известная техника из задачи.
 * - `addNum` — O(log n): вставка в кучу + максимум два переноса при ребалансировке.
 * - `findMedian` — O(1): просто читаем вершины куч.
 * - Переполнение не грозит (int в диапазоне -1e5..1e5, сумма двух вершин помещается в int), деление на 2.0 даёт double.
 * - Итого: решение оптимально по разумным критериям, без сортировки и без хранения отсортированного массива.
 */
