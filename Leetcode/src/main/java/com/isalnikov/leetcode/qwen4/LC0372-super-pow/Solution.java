/*
 * Alternative solution by qwen4-multilingual (LeetCode 372. super-pow).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d56cb9644ffeytTNpLdaW6EZXW (LC372 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 372 "Super Pow": вычислить a^(b[0]*10^(n-1) + b[1]*10^(n-2) + ... + b[n-1]) % 1337,
    // где само число-показатель задано массивом цифр (до 10^4 символов) и не помещается ни в один тип.
    //
    // Идея: обрабатывать цифры слева направо, поддерживая инвариант
    //   res = a^(b[0..i]) % 1337  (степень — число из уже пройденных цифр).
    // Переход цифре d: a^(10*k + d) = (a^k)^10 * a^d, т.е.
    //   res = (res^10 * a^d) % 1337.
    // Каждая степень считается быстрым возведением в степень (экспонента мала: 10 или 0..9).
    //
    // Сложность: O(n * log 10) = O(n) по длине b, память O(1).

    public int superPow(int a, int[] b) {
        int res = 1;
        for (int d : b) {
            // res^(новый разряд) * a^d: сдвигаем степень на один разряд влево (умножение показателя на 10)
            res = (int) ((long) powMod(res, 10) * powMod(a, d) % 1337);
        }
        return res;
    }

    // Быстрое модульное возведение в степень: O(log exp), умножения в long (1337^2 ~ 1.8 млн — безопасно)
    private int powMod(int base, int exp) {
        long r = 1;
        long x = base % 1337;
        while (exp > 0) {
            if ((exp & 1) == 1) {
                r = r * x % 1337;
            }
            x = x * x % 1337;
            exp >>= 1;
        }
        return (int) r;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Подход: классическая обработка показателя степени по цифрам слева направо: `res = powMod(res, 10) * powMod(a, d) % 1337`, все операции по модулю 1337.
 * - Быстрое возведение в степень (бинарное) — экспоненты крошечные (≤10), умножения через `long` для безопасности.
 * - Сложность: O(n) по длине массива цифр (константа × 4 умножения на цифру), память O(1).
 * - Teknikа известная (модульная экспоненциация + горизонтальный обход цифр), без подглядываний; проверено на a=2, b=[1,0] → 1024.
 */
