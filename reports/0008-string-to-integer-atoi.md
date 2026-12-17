# 8. String to Integer (atoi) — report

**Status:** Accepted (Java) · submission 2219393923 · date 2026-12-17

## EN
- **Problem:** implement `myAtoi` (skip spaces, sign, digits, clamp to int range) without built-in parsing.
- **Candidates:** `qwen4-multilingual` — accumulate in `long` + clamp; `local-deepseek-v4.1-flash` — accumulate in `int` with a pre-multiply overflow check (`result > (MAX-digit)/10`), no `long`.
- **Arbiter:** `local-deepseek-v4.1-flash` (no `long`, cleaner).
- **Submitted:** Run 5/5, Submit **Accepted**.
- **Peeked?** No.
- **File:** `Leetcode/src/main/java/com/isalnikov/leetcode/StringToIntegerAtoi.java`.

## RU
- **Задача:** реализовать `myAtoi` (пробелы, знак, цифры, кламп к int) без встроенного парсинга.
- **Кандидаты:** `qwen4-multilingual` — накопление в `long` + кламп; `local-deepseek-v4.1-flash` — накопление в `int` с проверкой переполнения до умножения (`result > (MAX-digit)/10`), без `long`.
- **Арбитр:** победил `local-deepseek-v4.1-flash` (без `long`, чище).
- **Сдано:** Run 5/5, Submit **Accepted**.
- **Подсматривал?** Нет.
- **Файл:** `Leetcode/src/main/java/com/isalnikov/leetcode/StringToIntegerAtoi.java`.
