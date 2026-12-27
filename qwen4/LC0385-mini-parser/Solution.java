/*
 * Alternative solution by qwen4-multilingual (LeetCode 385. mini-parser).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d56b129d6ffeHLbGEAzFZf2P5l (LC385 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 385: "Mini Parser".
    // По строке, REPRESENTING вложенный список целых (например "[123,[456,[789]]]"),
    // построить дерево NestedInteger. Вход гарантированно валиден:
    // без пробелов, со сбалансированными скобками, возможны отрицательные числа
    // и пустые вложенные списки "[]".
    //
    // Идея: нисходящий рекурсивный разбор (recursive descent) с общим указателем pos.
    //   '[' -> открываем список (рекурсивно);
    //   цифра/'-' -> читаем целое число;
    //   ',' -> следующий элемент;
    //   ']' -> закрыть текущий список (выход из рекурсии).
    // Каждый символ обрабатывается ровно один раз — это и есть ключевой инсайт.

    private int pos; // общий указатель позиции по строке s

    public NestedInteger deserialize(String s) {
        pos = 0;
        // Страховка: если на вход пришёл просто "123" (не список),
        // по спецификации вход всегда "[...]", но обработаем и этот случай.
        if (s.charAt(pos) != '[') {
            return new NestedInteger(Integer.parseInt(s));
        }
        return parse(s);
    }

    // Разбор, предполагая, что s.charAt(pos) == '['.
    private NestedInteger parse(String s) {
        pos++; // пропускаем '['
        NestedInteger result = new NestedInteger(); // пустой список

        // Пустой список "[]": сразу ']'.
        if (s.charAt(pos) == ']') {
            pos++;
            return result;
        }

        while (true) {
            if (s.charAt(pos) == '[') {
                // Вложенный список — рекурсивный спуск.
                result.add(parse(s));
            } else {
                // Целое число: необязательный '-' и цифры.
                int start = pos;
                if (s.charAt(pos) == '-') pos++;
                while (pos < s.length() && Character.isDigit(s.charAt(pos))) pos++;
                result.add(new NestedInteger(Integer.parseInt(s.substring(start, pos))));
            }
            // После элемента: ',' — продолжение, ']' — конец текущего списка.
            if (pos < s.length() && s.charAt(pos) == ',') {
                pos++;
                continue;
            }
            if (pos < s.length() && s.charAt(pos) == ']') {
                pos++;
                break;
            }
        }
        return result;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Подход: классический recursive descent — рекурсивная функция `parse` разбирает вложенные списки, общий указатель `pos` движется по строке вперёд; отрицательные числа и пустые списки `[]` обрабатываются явно.
 * - Сложность: время O(n), где n — длина строки (каждый символ читается O(1) раз); память O(d) на стек рекурсии, где d — максимальная глубина вложенности (+ память на результат).
 * - Known technique — стандартный парсинг вложенных структур рекурсией с указателем; ничего не подглядывал, шаблон из условия лишь доработан (страховка для одиночного числа и границы по длине строки).
 */
