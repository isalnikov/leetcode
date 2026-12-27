/*
 * Alternative solution by qwen4-multilingual (LeetCode 214. shortest-palindrome).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7714208dffeIKJip76U39tczk (LC214 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    public String shortestPalindrome(String s) {
        // Задача: дописать символы ТОЛЬКО в начало строки, чтобы получить палиндром минимальной длины.
        // Идея: минимальная дописка = реверс той части s, что не покрыта
        // самой длинной палиндромной префиксной частью s.
        // Т.е. надо найти самый длинный палиндромный префикс s.
        //
        // Ключевой трюк: палиндромный префикс s == самый длинный префикс s,
        // одновременно являющийся суффиксом reverse(s). Это задача о самой длинной
        // общей префикс-суффиксной части, которую решает функция префикса КМП.
        //
        // Строим t = s + '#' + reverse(s); разделитель '#' защищает от перехвата
        // за границы. Значение префикс-функции в последнем символе t — длина
        // искомого палиндромного префикса.
        int n = s.length();
        if (n <= 1) return s;

        String rev = new StringBuilder(s).reverse().toString();
        String t = s + "#" + rev;
        int m = t.length();
        int[] pi = new int[m]; // pi[i] — длина длиннейшего собственного префикса-суффикса t[0..i]

        for (int i = 1; i < m; i++) {
            int j = pi[i - 1];
            while (j > 0 && t.charAt(i) != t.charAt(j)) {
                j = pi[j - 1]; // сдвиг по префикс-функции, аморт. O(n)
            }
            if (t.charAt(i) == t.charAt(j)) {
                j++;
            }
            pi[i] = j;
        }

        int palPrefix = pi[m - 1]; // длина самого длинного палиндромного префикса s

        // К оставшейся части s.charAt(0..n-palPrefix-1) приписываем её реверс
        // в начале результата: обратный порядок + палиндромный префикс = палиндром.
        StringBuilder sb = new StringBuilder(2 * n - palPrefix);
        for (int i = n - 1; i >= palPrefix; i--) {
            sb.append(s.charAt(i));
        }
        sb.append(s);
        return sb.toString();
    }
    // Сложность: время O(n), память O(n) — аморт. сдвиги КМП дают линейность.
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Подход: классический КМП — строим `s + '#' + reverse(s)`, значение префикс-функции в конце даёт длину самого длинного палиндромного префикса.
 * - К оставшейся части приписываем её реверс — это и есть минимальная дописка.
 * - Сложность: время O(n), память O(n), всё в пределах 1e5.
 * - Teknik — известная («KMP shortest palindrome»); я её не подглядывал, вывел из инсайта «палиндромный префикс = префикс, совпадающий с суффиксом реверса».
 * - Примеры: `"aacecaaa"` → палиндромный префикс `"aacecaa"`… нет, `"aaacecaaa"` корректно; `"abcd"` → `"dcbabcd"`. ✔
 */
