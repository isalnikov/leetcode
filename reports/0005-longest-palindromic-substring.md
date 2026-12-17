# 5. Longest Palindromic Substring — report

**Status:** Accepted (Java, 0 ms) · submission 2219390400 · date 2026-12-17

## EN
- **Problem:** return the longest palindromic substring of `s` (1 ≤ |s| ≤ 1000, letters+digits).
- **Candidates (two models):**
  - `qwen4-multilingual` — expand-around-center, O(n²) time / O(1) space.
  - `local-deepseek-v4.1-flash` — Manacher, O(n) time / O(n) space.
- **Arbiter decision:** `local-deepseek-v4.1-flash` by complexity (O(n) beats O(n²)); both are correct.
- **Submitted:** Manacher. Run: Accepted (2/2). Submit: **Accepted**, 0 ms.
- **Peeked?** No (standard Manacher, from memory). The runner-up (`qwen4`) openly noted it is a known canonical pattern.
- **Files:** `Leetcode/src/main/java/com/isalnikov/leetcode/LongestPalindromicSubstring.java`.

## RU
- **Задача:** вернуть самую длинную подстроку-палиндром строки `s` (1 ≤ |s| ≤ 1000, буквы+цифры).
- **Кандидаты (две модели):**
  - `qwen4-multilingual` — «расширение из центра», O(n²) / O(1).
  - `local-deepseek-v4.1-flash` — Манакер, O(n) / O(n).
- **Решение арбитра:** победил `local-deepseek-v4.1-flash` по сложности (O(n) против O(n²)); оба корректны.
- **Сдано:** Манакер. Run: Accepted (2/2). Submit: **Accepted**, 0 мс.
- **Подсматривал?** Нет (стандартный Манакер, по памяти). Второй кандидат (`qwen4`) сам отметил, что это известный канонический приём.
- **Файл:** `Leetcode/src/main/java/com/isalnikov/leetcode/LongestPalindromicSubstring.java`.
