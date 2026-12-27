/*
 * Alternative solution by qwen4-multilingual (LeetCode 89. gray-code).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a071cbfffe5yHIehdM5PA4r4 (LC89 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

// Задача 89: «Gray Code» — построить последовательность n-битных кодов Грея:
// начинается с 0, каждый следующий отличается ровно одним битом,
// покрывает все значения 0..2^n - 1 (каждое ровно один раз).
//
// Идея (известный приём): код Грея получается прямой формулой
//     gray(i) = i ^ (i >>> 1)   для i = 0..2^n - 1
// Инсайт: бит i-го числа XOR со сдвинутым на 1 вправо сам себя гарантирует,
// что соседние элементы отличаются ровно одним битом (при i -> i+1 в двоичной
// записи меняется чётное число младших единиц + одна, а XOR-сдвиг сохраняет
// это свойство), и отображение биективно — все значения различны.
//
// Сложность: время O(2^n), дополнительная память O(1) (кроме результата O(2^n)).
class Solution {
    public List<Integer> grayCode(int n) {
        int total = 1 << n;
        List<Integer> res = new ArrayList<>(total);
        for (int i = 0; i < total; i++) {
            res.add(i ^ (i >> 1));
        }
        return res;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:** Использовал известный стандартный приём — формулу прямого построения кода Грея `i ^ (i >> 1)` для всех `i` от 0 до 2^n−1. Время O(2^n), память O(1) сверх выходного списка. Ничего не подглядывал — это классическое решение задачи, проверенное формулой биективного отображения.
 */
