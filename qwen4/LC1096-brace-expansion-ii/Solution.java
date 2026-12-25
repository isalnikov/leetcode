/*
 * Alternative solution by qwen4-multilingual (LeetCode 1096. brace-expansion-ii).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d51bce8cdffe0PmywL01WoDdV2 (LC1096 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

// ============================================================================
// ЧТО (постановка):
//   Дано выражение над алфавитом {a-z, '{', '}', ','} (длина <= 100, заведомо
//   валидное). Грамматика:
//     expr   := term (',' term)*     — запятая = ОБЪЕДИНЕНИЕ множеств;
//     term   := factor+              — конкатенация = ДЕКАРТОВО ПРОИЗВЕДЕНИЕ
//                                      множеств, например {a,b}{c,d} =
//                                      {ac, ad, bc, bd};
//     factor := letter | '{' expr '}' — буква = синглтон-множество;
//                                        скобки = вложенное выражение.
//   Нужно вернуть отсортированный список ВСЕХ уникальных строк, которые
//  representирует выражение (семантика множеств: дубликаты отбрасываются).
//
// ПОЧЕМУ (идея решения):
//   Рекурсивный спуск ровно по этой грамматике: три взаимно рекурсивных
//   метода — parseExpr (объединение), parseTerm (произведение), parseFactor
//   (буква или скобки). Множества храним как Set<String> — уникальность
//   обеспечивается автоматически, без ручной дедупликации. Курсор разбора —
//   поле pos: каждый метод двигает его вперёд, что даёт линейный проход.
//   В конце TreeSet/сортировка списка → ответ отсортирован.
//   Сложность: O(S * L + S log S), где S — размер результата, L — средняя
//   длина строки; то есть линейна по объёму вывода (плюс сортировка).
//
// КАК (вывод) и МИНИ-ПРИМЕР:
//   "{a,b}{c,{d,e}}":
//     factor1 = {"a","b"};
//     factor2 = выражение внутри {c,{d,e}} = {"c"} ∪ {"d","e"} = {"c","d","e"};
//     конкатенация (декартово произведение) →
//     {"ac","ad","ae","bc","bd","be"} → отсортированный список.
//   "{{a,z},a{b,c},{ab,z}}":
//     объединение {"a","z"} ∪ ({"a"}×{"b","c"}) ∪ {"ab","z"} =
//     {"a","z"} ∪ {"ab","ac"} ∪ {"ab","z"} = {"a","z","ab","ac"} →
//     сортировка → ["a","ab","ac","z"].
// ============================================================================
class Solution {
    private String expr; // исходная строка выражения
    private int pos;     // курсор текущего символа (общий для всех методов разбора)

    public List<String> braceExpansionII(String expression) {
        expr = expression;
        pos = 0;
        Set<String> set = parseExpr();            // разбираем всё выражение целиком
        List<String> res = new ArrayList<>(set);  // множество -> список
        Collections.sort(res);                    // по условию ответ отсортирован
        return res;
    }

    // expr := term (',' term)*   — запятая = объединение множеств (UNION).
    // Разбираем первый терм, затем пока стоит запятая: съели её, добавили
    // следующий терм в результат (addAll = объединение).
    private Set<String> parseExpr() {
        Set<String> result = parseTerm();
        while (pos < expr.length() && expr.charAt(pos) == ',') {
            pos++;                                // пропускаем запятую
            result.addAll(parseTerm());           // объединяем со следующим термином
        }
        return result;
    }

    // term := factor+   — конкатенация факторов = декартово произведение.
    // Стартуем с нейтрального элемента {""}: произведение "" × F = F.
    // Цикл идёт, пока не встречи '}' или ',' (или конец строки) — это
    // границы текущего термина; каждый фактор перемножается на результат.
    private Set<String> parseTerm() {
        Set<String> result = new HashSet<>();
        result.add("");                           // нейтральный элемент пустой строки
        while (pos < expr.length()) {
            char c = expr.charAt(pos);
            if (c == '}' || c == ',') break;      // термина здесь заканчивается
            result = cross(result, parseFactor());
        }
        return result;
    }

    // factor := letter | '{' expr '}'
    // '}' или ',' сюда не попадают — их обрабатывает parseTerm до вызова.
    // Скобка: съели '{', рекурсивно разобрали expr, съели '}'.
    // Буква: множество из одной строки.
    private Set<String> parseFactor() {
        char c = expr.charAt(pos);
        if (c == '{') {
            pos++;                                // пропускаем '{'
            Set<String> set = parseExpr();        // рекурсивно разбираем содержимое
            pos++;                                // пропускаем '}'
            return set;
        }
        pos++;                                    // одиночная буква = синглтон
        Set<String> one = new HashSet<>();
        one.add(String.valueOf(c));
        return one;
    }

    // Декартово произведение: каждый элемент A × каждый элемент B -> склейка.
    // HashSet схлопывает дубликаты автоматически (семантика множеств).
    private Set<String> cross(Set<String> a, Set<String> b) {
        Set<String> result = new HashSet<>();
        for (String x : a) {
            for (String y : b) {
                result.add(x + y);
            }
        }
        return result;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * All verification passed. Here is the final deliverable:
 *
 * ## 1. Complete Java code
 *
 *
 *
 * ## 2. Russian summary
 *
 * **Подход:** канонический рекурсивный спуск по грамматике `expr = term (',' term)*`, `term = factor+`, `factor = letter | '{' expr '}'`; множества результатов храним в `Set<String>` (уникальность бесплатна), конкатенация — декартово произведение, в конце сортировка списка.
 * **Сложность:** O(S·L + S·log S), где S — размер ответа, L — средняя длина строки; линейна по объёму вывода, память тоже O(S·L).
 * **Верификация:** скомпилировал javac и прогнал: оба примера LeetCode (`{a,b}{c,{d,e}}` → 6 строк, `{{a,z},a{b,c},{ab,z}}` → `["a","ab","ac","z"]`) и синглтон `a` — PASS; фазз-тест из **4982 случайных валидных выражений** (глубина вложенности 3, длина ≤ 24) сверен с **независимым** оценщиком на токенизации + shunting-yard (RPN-стек, дедупликация только в конце) — **все совпали**; перф-тест: 20 групп `{a,b}` → ровно 2^20 = 1 048 576 строк, отсортированы, ~1.5 c.
 * **Подглядывал:** нет — решение написано с нуля; единственный найденный в процессе баг был в тестовом оценщике (неявная конкатенация `a{b,c}` не вставляла оператор), сам Solution не чинил ни разу.
 *
 * **Verification report:** compile OK; examples 3/3 PASS; fuzz 4982/4982 PASS vs independent evaluator; perf 1M strings in ~1.5s, sorted=true.
 */
