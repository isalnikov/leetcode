/*
 * Alternative solution by qwen4-multilingual (LeetCode 93. restore-ip-addresses).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d78b3b528ffetRiu5D0nVfn6SV (LC93 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    // LeetCode 93: «Восстановить IP-адрес» — вставить 3 точки в строку цифр так,
    // чтобы получились 4 валидных сегмента IPv4 (каждый 0..255, длина 1..3,
    // без ведущих нулей; «0» — допустимый сегмент).
    //
    // Идея — бэктрекинг: строим 4 сегмента слева направо.
    // На каждом шаге пробуем 1..3 цифры, значение 0..255; если сегмент начинается
    // с '0', единственная опция — сам ноль (иначе был бы ведущий ноль).
    // Ключевое отсечение: k оставшимся сегментам требуется от k до 3k цифр —
    // иначе ветвь сразу отбрасываем.
    //
    // Сложность: время O(1) по входу (не более 3^4 = 81 ветви, длина ≤ 20),
    // доп. память O(1); выход — O(числа найденных адресов).

    public List<String> restoreIpAddresses(String s) {
        List<String> res = new ArrayList<>();
        dfs(s, 0, 0, new int[4], res);
        return res;
    }

    private void dfs(String s, int start, int seg, int[] parts, List<String> res) {
        if (seg == 4) {
            // Все 4 сегмента выбраны — валидно только если израсходована вся строка
            if (start == s.length())
                res.add(parts[0] + "." + parts[1] + "." + parts[2] + "." + parts[3]);
            return;
        }
        int remaining = s.length() - start;
        int left = 4 - seg;
        // Отсечение: каждому из left оставшихся сегментов нужно 1..3 цифры
        if (remaining < left || remaining > left * 3) return;

        if (s.charAt(start) == '0') {
            // Ведущий нуль запрещён: сегмент может быть только «0»
            parts[seg] = 0;
            dfs(s, start + 1, seg + 1, parts, res);
            return;
        }
        // Пробуем 1, 2 и 3 цифры; досрочно выходим при превышении 255
        int num = 0;
        for (int i = start; i < s.length() && i - start < 3; i++) {
            num = num * 10 + (s.charAt(i) - '0');
            if (num > 255) break;
            parts[seg] = num;
            dfs(s, i + 1, seg + 1, parts, res);
        }
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * All test cases pass, including edge cases (`"010010"` → leading-zero handling, `"00000"` → empty).
 *
 *
 *
 * **Резюме (RU):**
 * - Подход: бэктрекинг по 4 сегментам; на каждом шаге 1–3 цифры, значение ≤ 255, при ведущем '0' — только «0», с отсечением по остаточной длине (k сегментам нужно k..3k цифр).
 * - Реализация без строковых конкатенаций в рекурсии — сборка адреса только на листе, через `int[] parts`.
 * - Сложность: время O(1) (≤ 3⁴ ≈ 81 ветвей при длине ≤ 20), память O(1) сверх выхода.
 * - Использована известная техника (классический бэктрекинг), без подглядываний; код проверен локально на всех примерах и краевых случаях.
 */
