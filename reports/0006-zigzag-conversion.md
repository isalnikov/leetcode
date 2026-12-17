# 6. Zigzag Conversion — report

**Status:** Accepted (Java) · submission 2219391734 · date 2026-12-17

## EN
- **Problem:** write `s` in a zigzag over `numRows` rows, read line by line.
- **Candidates:** `qwen4-multilingual` — row simulation with direction; `local-deepseek-v4.1-flash` — index arithmetic on the cycle `2*(numRows-1)`.
- **Arbiter:** `local-deepseek-v4.1-flash` (single buffer, cycle insight; both O(n)).
- **Submitted:** index-arithmetic. Run 3/3, Submit **Accepted**.
- **Peeked?** No (standard technique).
- **File:** `Leetcode/src/main/java/com/isalnikov/leetcode/ZigzagConversion.java`.

## RU
- **Задача:** записать `s` зигзагом по `numRows` строкам и прочитать построчно.
- **Кандидаты:** `qwen4-multilingual` — симуляция с направлением; `local-deepseek-v4.1-flash` — индексы по циклу `2*(numRows-1)`.
- **Арбитр:** победил `local-deepseek-v4.1-flash` (один буфер, инсайт с циклом; оба O(n)).
- **Сдано:** индексная арифметика. Run 3/3, Submit **Accepted**.
- **Подсматривал?** Нет (стандартная техника).
- **Файл:** `Leetcode/src/main/java/com/isalnikov/leetcode/ZigzagConversion.java`.
