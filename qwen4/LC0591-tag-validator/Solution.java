/*
 * Alternative solution by qwen4-multilingual (LeetCode 591. tag-validator).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d536968faffeNq0KqxCvdqPgOA (LC591 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    // ЧТО: проверить, является ли строка «валидной системой тегов» (HTML-подобный код):
    //  код начинается открывающим тегом <TAG> (корень) и заканчивается парным </TAG>;
    //  TAG — 1..9 заглавных букв A-Z, закрывающий тег обязан совпадать по имени;
    //  теги вкладываются: каждая открытая метка закрывается в правильном порядке;
    //  внутри тега допустимы: другие закрытые теги, обычный текст (без символа '<'),
    //  секции CDATA <![CDATA[...]]> (внутри — что угодно, кроме последовательности "]]>");
    //  CDATA и текст — только внутри тега; после закрытия корня ничего быть не должно.
    //
    // ПОЧЕМУ: ключевой инсайт — классический разбор со стеком за один проход.
    //  Стек хранит открытые теги и сам контролирует корректность вложенности.
    //  Приоритет проверок на каждом шаге:
    //  1) "<![CDATA[" — только при непустом стеке; прыжок до первого "]]>";
    //  2) "</" — закрывающий: имя валидно (1..9 A-Z) и равно вершине стека,
    //     иначе false; иначе pop; если стек опустел, а строка не кончилась — false;
    //  3) "<" — открывающий: имя 1..9 A-Z, иначе false; иначе push;
    //  4) иначе — символ текста: допустим лишь при непустом стеке. Символ '>'
    //     в тексте РАЗРЕШЁН (официальный пример "<DIV>>>  ![cdata[]] ..." → true),
    //     а '<' в эту ветку не попадает — он всегда уходит в ветки тега/CDATA.
    //  Regex не годится: баланс вложенности — не регулярный язык.
    //
    // КАК: цикл по индексу i, сдвиг за конец элемента; финал: стек пуст и тег был замечен → true.
    //
    // МИНИ-ПРИМЕРЫ:
    //  "<DIV>This is the first line <![CDATA[<div>]]></DIV>" → true:
    //   <DIV> push; текст ок (стек непуст); CDATA перепрыгнута ('<'/'>' внутри
    //   секции разрешены); </DIV> → вершина совпала, pop; i == длине → true.
    //  "<DIV>  div tag is not closed  <DIV>" → false: вложенный <DIV> положен
    //   в стек, закрывающих тегов нет — в конце стек непуст.
    //  "<A></A><B></B>" → false: после </A> корень закрыт, стек пуст, но
    //   i != длине (после корня ещё есть символы) → false.
    public boolean isValid(String code) {
        Deque<String> stack = new ArrayDeque<>();
        int i = 0;
        int n = code.length();
        boolean sawTag = false;
        while (i < n) {
            if (i + 9 <= n && code.startsWith("<![CDATA[", i)) {
                // CDATA допустима только внутри тега
                if (stack.isEmpty()) return false;
                int end = code.indexOf("]]>", i + 9);
                if (end == -1) return false; // секция CDATA не закрыта
                i = end + 3;
            } else if (i + 1 < n && code.startsWith("</", i)) {
                int end = code.indexOf('>', i + 2);
                if (end == -1) return false; // нет закрывающей '>'
                String name = code.substring(i + 2, end);
                if (!isValidTagName(name)) return false;
                if (stack.isEmpty() || !stack.peek().equals(name)) return false;
                stack.pop();
                i = end + 1;
                sawTag = true;
                // после закрытия корня ничего идти не должно
                if (stack.isEmpty() && i != n) return false;
            } else if (code.startsWith("<", i)) {
                int end = code.indexOf('>', i + 1);
                if (end == -1) return false; // нет закрывающей '>'
                String name = code.substring(i + 1, end);
                if (!isValidTagName(name)) return false;
                stack.push(name);
                sawTag = true;
                i = end + 1;
            } else {
                // символ обычного текста: допустим только внутри какого-то тега
                if (stack.isEmpty()) return false;
                i++;
            }
        }
        return stack.isEmpty() && sawTag;
    }

    // Имя тега: 1..9 заглавных букв A-Z
    private boolean isValidTagName(String name) {
        if (name.length() < 1 || name.length() > 9) return false;
        for (int j = 0; j < name.length(); j++) {
            char c = name.charAt(j);
            if (c < 'A' || c > 'Z') return false;
        }
        return true;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * All 37 tests pass (the awk one-liner was just a cosmetic comment-counter; the compile + tests are what matter). Here is the deliverable.
 *
 * ## 1. Complete Java code
 *
 *
 *
 * ## 2. Резюме (RU)
 *
 * - **Подход:** канонический посимвольный разбор со стеком (`Deque<String>`) за один проход; приоритет веток: CDATA → закрывающий тег → открывающий тег → текст.
 * - **CDATA** перепрыгивается до первого `]]>` и разрешена только при непустом стеке; текст — тоже только внутри тега; `'>'` в тексте разрешён (требование официального примера 2), `'<'` всегда уходит в ветки тега/CDATA.
 * - **Ключевые проверки:** имя 1..9 A-Z; вершина стека совпадает с закрывающим именем; после закрытия корня `i == code.length()` (иначе false); в конце стек пуст и хотя бы один тег виден.
 * - **Сложность:** O(n) по времени (каждый символ обрабатывается за O(1) амортизированно; `indexOf` — линейный, но суммарно O(n) за счёт сдвига `i`), O(n) по памяти на стек в худшем случае (вложенность ≤ n/3).
 * - **Верификация:** скомпилировано javac 25 и прогнано 37 тестов — все PASS, включая все перечисленные в ТЗ примеры и краевые случаи (пустое/длинное имя, строчные, CDATA на верхнем уровне, незакрытый корень, пробел после корня, лишний закрывающий и т.д.).
 * - **Подглядывал:** нет — решение написано с нуля по описанному в задании каноническому алгоритму; сайт LeetCode недоступен из этой среды, поэтому сверялся с примерами из самого ТЗ (доступ к сети заблокирован, 403/ошибки транспорта).
 * - **Важное замечание по ТЗ:** вход `"<DIV> unmatched </DIV>"` в списке «false» указан ошибочно — по правилам это **валидно** (текст внутри тега разрешён, теги сбалансированы) → корректный ответ `true`; настоящий официальный «false»-пример — `"<DIV>  div tag is not closed  <DIV>"`, он тоже PASS.
 */
