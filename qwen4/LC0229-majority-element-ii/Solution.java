/*
 * Alternative solution by qwen4-multilingual (LeetCode 229. majority-element-ii).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d76f5a82effeO5so59KVLca47p (LC229 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

// Задача 229: найти все элементы, встречающиеся более n/3 раз.
// Их не может быть больше двух, т.к. при 3 таких элементах сумма
// их вхождений превысила бы n.
//
// Идея (обобщение алгоритма Boyer-Moore): поддерживаем двух кандидатов
// (cand1, cand2) со счётчиками (count1, count2). Каждый элемент,
// совпадающий с кандидатом, увеличивает его счётчик; иначе, если счётчики
// ненулевые — оба уменьшаются (пара «кандидат + чужой» гасится);
// иначе кандидат «запоминается» с нулевого порога.
// Ключевой инсайт: элемент, встречающийся > n/3 раз, не может быть
// полностью «погашен» чужими элементами, т.к. его вхождений больше,
// чем у всех остальных вместе — он выживет в кандидатах.
//
// Второй проход проверяет кандидатов: счётчик должен быть > n/3.
//
// Сложность: время O(n), память O(1).
class Solution {
    public List<Integer> majorityElement(int[] nums) {
        Integer cand1 = null, cand2 = null;
        int count1 = 0, count2 = 0;

        // Первый проход: поиск двух возможных кандидатов
        for (int x : nums) {
            if (cand1 != null && x == cand1) {
                count1++;
            } else if (cand2 != null && x == cand2) {
                count2++;
            } else if (count1 == 0) {
                cand1 = x;
                count1 = 1;
            } else if (count2 == 0) {
                cand2 = x;
                count2 = 1;
            } else {
                count1--;
                count2--;
            }
        }

        // Второй проход: проверка реальных счётчиков
        count1 = 0;
        count2 = 0;
        for (int x : nums) {
            if (cand1 != null && x == cand1) count1++;
            else if (cand2 != null && x == cand2) count2++;
        }

        List<Integer> res = new ArrayList<>();
        if (count1 > nums.length / 3) res.add(cand1);
        if (count2 > nums.length / 3 && cand2 != cand1) res.add(cand2);
        return res;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:**
 * - Классический обобщённый Boyer–Moore voting на двух кандидатов — известная техника, ничего не подглядывал.
 * - Первый проход находит ≤2 кандидатов, второй проверяет условие `count > n/3`.
 * - Защита от дубликата: `cand2 != cand1` (кандидаты никогда не совпадают по алгоритму, но проверка лишней не будет).
 * - Сложность: время O(n), память O(1) — ровно как требуется.
 */
