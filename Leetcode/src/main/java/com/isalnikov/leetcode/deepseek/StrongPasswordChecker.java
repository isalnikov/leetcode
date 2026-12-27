/**
 * LeetCode 420 — Strong Password Checker (Hard).
 * https://leetcode.com/problems/strong-password-checker/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — первым верифицирован:
 * BFS-перебор 5370 кейсов (n<=12) + жадность удалений сверена с точным DP
 * на 20008 конфигурациях (0 расхождений). B заметил, что в ТЗ арбитора
 * пропущено ограничение длины <= 20 — учтено.
 *
 * ЧТО: сильный пароль = длина [6,20] + нижняя/верхняя/цифра + нет рёнов >= 3.
 * Операции: insert/delete/replace (стоимость 1). Минимум операций.
 *
 * ПОЧЕМУ (кейс-анализ):
 *   n < 6: обязательны вставки 6-n; каждая вставка может закрыть недостающий
 *     тип и/или разбить серию → ответ max(6-n, missing).
 *   6 <= n <= 20: серия длины L требует floor(L/3) замен; каждая замена может
 *     «заодно» добавить недостающий тип → ответ max(replace, missing).
 *   n > 20: обязательны delete = n-20; удаления выгоднее всего тратить на
 *     уменьшение replace: серия L%3==0 — 1 удаление на -1 замену, L%3==1 — 2,
 *     L%3==2 — 3; последующие уменьшения — по 3 удаления.
 *
 * КАК: серия = maximal run >= 3; cheap[r] = число серий с L%3==r;
 *   жадно: cheap[0] по 1, cheap[1] по 2, остаток по 3 (сверено с DP).
 *
 * МИНИ-ПРИМЕРЫ: "aaa111": серии "aaa","111" → replace=2, missing=1(upper) →
 *   max(2,1)=2. "1a": n=2 → вставки 4, missing=1 → max(4,1)=4.
 *   n=25 с одной серой "a"*25: delete=5; cheap[1]=1 (25%3==1) → 2 удаления
 *   снимают 1 замену; остальные 3 — ещё 1 (по 3) → replace 8→6; ответ 5+6.
 *
 * Время O(n), память O(1).
 */
package com.isalnikov.leetcode.deepseek;

public class StrongPasswordChecker {

    /**
     * Задача: минимальное число операций (insert/delete/replace), чтобы
     * пароль стал сильным (длина [6,20], 3 класса символов, рёны < 3).
     */
    public int strongPasswordChecker(String password) {
        int n = password.length();

        boolean hasLower = false, hasUpper = false, hasDigit = false;
        for (int i = 0; i < n; i++) {
            char c = password.charAt(i);
            if (Character.isLowerCase(c)) hasLower = true;
            else if (Character.isUpperCase(c)) hasUpper = true;
            else if (Character.isDigit(c)) hasDigit = true;
        }
        int missing = (hasLower ? 0 : 1) + (hasUpper ? 0 : 1) + (hasDigit ? 0 : 1);

        if (n < 6) {
            return Math.max(6 - n, missing);
        }

        int replace = 0;
        int[] cheap = new int[3];
        for (int i = 0; i < n; ) {
            int j = i + 1;
            while (j < n && password.charAt(j) == password.charAt(i)) j++;
            int len = j - i;
            if (len >= 3) {
                replace += len / 3;
                cheap[len % 3]++;
            }
            i = j;
        }

        int delete = Math.max(0, n - 20);
        if (delete == 0) {
            return Math.max(replace, missing);
        }

        int rem = delete;
        int use = Math.min(cheap[0], rem);
        replace -= use;
        rem -= use;

        use = Math.min(cheap[1], rem / 2);
        replace -= use;
        rem -= use * 2;

        use = Math.min(replace, rem / 3);
        replace -= use;

        return delete + Math.max(replace, missing);
    }
}
