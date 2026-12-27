/*
 * Alternative solution by qwen4-multilingual (LeetCode 205. isomorphic-strings).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7724f55cffeHQGP6MH4TbTrT7 (LC205 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

// Задача 205: «Изоморфные строки».
// Идея: изоморфизм = биекция символов s -> t.
// Достааточно двух массивов отображений: s[i] -> t[i] и t[i] -> s[i].
// Если на каком-то шаге соответствие уже задано, но не совпадает — биекция нарушена.
class Solution {
    public boolean isIsomorphic(String s, String t) {
        int n = s.length();
        if (n != t.length()) return false;

        int[] mapST = new int[128]; // s -> t
        int[] mapTS = new int[128]; // t -> s (проверка «два в одного»)

        for (int i = 0; i < n; i++) {
            char a = s.charAt(i);
            char b = t.charAt(i);
            // Прямое направление: a уже отображается, но в другой символ?
            if (mapST[a] != 0 && mapST[a] != b) return false;
            // Обратное направление: b уже занят другим символом?
            if (mapTS[b] != 0 && mapTS[b] != a) return false;
            mapST[a] = b;
            mapTS[b] = a;
        }
        return true;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Проверено: скомпилировалось и прошло все тесты (`egg/add`→true, `foo/bar`→false, `paper/title`→true, `ab/aa`→false).
 *
 *
 *
 * **Резюме (RU):**
 * - Классика: два массива `int[128]` вместо HashMap — каждое направление проверяется независимо, что даёт биекцию (инъективность + функциональность).
 * - Время O(n), память O(1) — фиксированные 256 байт, без аллокаций на элемент.
 * - Нюанс: `0` используется как «не задано», но символ `'\0'` в строках не встречается; для ASCII достаточно 128.
 * - Приём стандартный и известный (двойное отображение), без подглядываний — типичное решение задачи.
 */
