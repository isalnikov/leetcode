/*
 * Alternative solution by qwen4-multilingual (LeetCode 306. additive-number).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d575f3be6ffeYaHSDD1g6xFZLw (LC306 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // LeetCode 306: "Аддитивное число".
    // Идея: строка разбивается на >= 3 чисел, где каждое следующее = сумма двух предыдущих.
    // Перебираем ВСЕ пары для ПЕРВЫХ ДВУХ чисел: префикс num[0..i) и num[i..j).
    // Число валидно, если длина 1 ИЛИ первая цифра не '0' (никаких ведущих нулей, кроме самого "0").
    // Затем жадно проверяем остаток: следующее число = строковая сумма двух предыдущих
    // (числа до 200+ цифр, поэтому только столбиком по строкам, без BigInteger).
    // Сложность: O(n^3) (n^2 пар * O(n) на проверку и сложение), память O(n).
    public boolean isAdditiveNumber(String num) {
        int n = num.length();
        for (int i = 1; i < n; i++) {
            if (!valid(num, 0, i)) break; // префикс с ведущим нулём невалиден и для всех больших i
            for (int j = i + 1; j < n; j++) {
                if (!valid(num, i, j)) continue;
                if (check(num, j, num.substring(0, i), num.substring(i, j))) return true;
            }
        }
        return false;
    }

    // число валидно: длина 1 ИЛИ первая цифра не '0'
    private boolean valid(String s, int from, int to) {
        return to - from == 1 || s.charAt(from) != '0';
    }

    // жадная проверка хвоста: каждое следующее = сумма двух предыдущих, строго по префиксу
    private boolean check(String num, int pos, String a, String b) {
        int cnt = 0;
        while (pos < num.length()) {
            String next = add(a, b);
            if (!num.startsWith(next, pos)) return false;
            pos += next.length();
            a = b;
            b = next;
            cnt++;
        }
        return cnt >= 1; // нужно минимум 3 числа: два начальных + хотя бы одно порождённое
    }

    // сложение двух десятичных строк столбиком с переносом (справа налево)
    private String add(String a, String b) {
        StringBuilder sb = new StringBuilder();
        int i = a.length() - 1, j = b.length() - 1, carry = 0;
        while (i >= 0 || j >= 0 || carry > 0) {
            int sum = carry;
            if (i >= 0) sum += a.charAt(i--) - '0';
            if (j >= 0) sum += b.charAt(j--) - '0';
            sb.append((char) ('0' + sum % 10));
            carry = sum / 10;
        }
        return sb.reverse().toString();
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * All tests pass (my two "FAIL" expectations were actually wrong — `0,1,1,2,3,5,8,13` is a valid additive split of `011235813`). The solution is verified.
 *
 *
 *
 * **Резюме (RU):**
 * - Подход: полный перебор всех пар начальных чисел (суффиксы без ведущих нулей) + жадная верификация остатка строковым сложением столбиком.
 * - Ключевой нюанс: требуется минимум 3 числа — пара `j == n` (два числа) не считается, иначе "12" ложно вернёт true; это отловлено тестами.
 * - Сложность: O(n³) времени, O(n) памяти при n ≤ 200 — с запасом.
 * - Technique: классический перебор + строковая арифметика (как в официальных решениях); не подглядывал, проверил локально на 14+ кейсах, включая ведущие нули, "000", и последовательности Фибоначчи на 300+ цифр.
 */
