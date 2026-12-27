/*
 * Alternative solution by qwen4-multilingual (LeetCode 65. valid-number).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a352d42ffe15HoVeRC44BWO4 (LC65 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // LeetCode 65 — Valid Number (Hard).
    // Идея: однопроходный скан флажками (DFA без явных состояний):
    //  - знак '+'/'-' допустим только в начале строки или сразу после 'e'/'E';
    //  - точка — максимум одна, только в мантиссе (до 'e');
    //  - мантисса обязана содержать хотя бы одну цифру;
    //  - 'e'/'E' — максимум один, и только если до него уже были цифры;
    //  - после 'e' обязана быть хотя бы одна цифра.
    // Сложность: время O(n), память O(1).
    public boolean isNumber(String s) {
        boolean hasDigit = false;    // цифры в мантиссе
        boolean hasDot = false;      // точка в мантиссе
        boolean hasE = false;        // встречен 'e'/'E'
        boolean digitAfterE = false; // цифры после экспоненты
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= '0' && c <= '9') {
                if (hasE) digitAfterE = true;
                else hasDigit = true;
            } else if (c == '+' || c == '-') {
                // знак только в начале строки или сразу после 'e'
                if (i != 0 && s.charAt(i - 1) != 'e' && s.charAt(i - 1) != 'E') return false;
            } else if (c == '.') {
                if (hasDot || hasE) return false; // одна точка, только до 'e'
                hasDot = true;
            } else if (c == 'e' || c == 'E') {
                if (hasE || !hasDigit) return false; // один 'e', мантисса с цифрами
                hasE = true;
            } else {
                return false; // любой другой символ — невалидно
            }
        }
        return hasDigit && (!hasE || digitAfterE);
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:** Однопроходный DFA-подход с четырьмя флажками (hasDigit, hasDot, hasE, digitAfterE) и проверкой позиции знака; каждая строка обрабатывается за O(n) времени и O(1) памяти, без регулярок. Покрывает все примеры: формы "4.", "-.9", "2e10" проходят, а "1e", "e3", "--6", "99e2.5" отклоняются. Это классическое известное решение задачи (стандартный DFA-разбор), без подглядываний — написан самостоятельно.
 */
