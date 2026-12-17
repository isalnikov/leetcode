# 36. Valid Sudoku — report

**Status:** Accepted (Java) · submission 2219412908 · date 2026-12-17

## EN
- **Problem:** validate a 9x9 sudoku (rows/cols/3x3 boxes, no repeats).
- **Candidates:** `qwen4` — BUGGY (single seen arrays, not reset per row/col/box → checks a global uniqueness); `local-deepseek` — correct (`boolean[9][9]` per row/col/box).
- **Arbiter:** `local-deepseek-v4.1-flash` (**caught a qwen4 bug**).
- **Submitted:** Run 2/2, Submit **Accepted**.
- **Peeked?** No.
- **File:** `Leetcode/src/main/java/com/isalnikov/leetcode/ValidSudoku.java`.

## RU
- **Задача:** валидация судоку 9x9 (строки/столбцы/боксы 3x3, без повторов).
- **Кандидаты:** `qwen4` — С БАГОМ (единые seen-массивы без сброса → проверял глобальную уникальность); `local-deepseek` — корректен (`boolean[9][9]`).
- **Арбитр:** победил `local-deepseek-v4.1-flash` (**поймал баг qwen4**).
- **Сдано:** Run 2/2, Submit **Accepted**.
- **Подсматривал?** Нет.
- **Файл:** `Leetcode/src/main/java/com/isalnikov/leetcode/ValidSudoku.java`.
