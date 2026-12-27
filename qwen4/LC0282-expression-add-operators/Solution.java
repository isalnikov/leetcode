/*
 * Alternative solution by qwen4-multilingual (LeetCode 282. expression-add-operators).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d579076f7ffeAyzU5LvhrAOGLA (LC282 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

// LeetCode 282. Expression Add Operators (Hard)
//
// Задача: расставить между цифрами строки num знаки '+', '-', '*' (или склеить
// цифры в многозначные числа) так, чтобы выражение равнялось target.
// Правила: без ведущих нулей в числе (кроме самой "0"), '*' приоритетнее '+/-'.
//
// Идея (бэктрекинг + приём с "последним слагаемым"):
// Строим выражение слева направо. Храним total — значение выражения С УЖЕ
// применёнными +/-. Ключевой трюк для приоритета '*': помним last — последнее
// слагаемое (с его знаком). Когда добавляем '*cur', надо отменить прошлое
// "+last" и заменить его на "+last*cur":
//     newTotal = total - last + last * cur,  newLast = last * cur.
// Так '*'-приоритет восстанавливается без скобок и без стека.
// long для total/last — защита от переполнения на многозначных числах
// (до 10^10 само число, а произведений может дать до ~10^19).
class Solution {
    public List<String> addOperators(String num, int target) {
        List<String> res = new ArrayList<>();
        if (num == null || num.isEmpty()) return res;
        dfs(num, target, 0, new StringBuilder(), 0L, 0L, res);
        return res;
    }

    // pos — куда встать, path — текущее выражение,
    // total — текущее значение, last — последнее слагаемое (со знаком)
    private void dfs(String num, int target, int pos, StringBuilder path,
                     long total, long last, List<String> res) {
        if (pos == num.length()) {                 // дошли до конца
            if (total == target) res.add(path.toString());
            return;
        }
        int len = path.length();
        for (int end = pos; end < num.length(); end++) {
            // Leading zeros: число может начинаться с '0' только если это сама "0".
            // Если текущая цифра '0', разрешена лишь длина 1 — дальше обрываем.
            if (end > pos && num.charAt(pos) == '0') break;

            long cur = Long.parseLong(num.substring(pos, end + 1));
            String curStr = num.substring(pos, end + 1);

            if (pos == 0) {
                // первое число: ничего не применяем
                path.setLength(0);
                path.append(curStr);
                dfs(num, target, end + 1, path, cur, cur, res);
            } else {
                // '+'
                path.setLength(len);
                path.append('+').append(curStr);
                dfs(num, target, end + 1, path, total + cur, cur, res);

                // '-'
                path.setLength(len);
                path.append('-').append(curStr);
                dfs(num, target, end + 1, path, total - cur, -cur, res);

                // '*': отменяем прошлое "+last", заменяем на "+last*cur"
                path.setLength(len);
                path.append('*').append(curStr);
                dfs(num, target, end + 1, path, total - last + last * cur, last * cur, res);
            }
        }
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:**
 * - Подход: классический бэктрекинг слева направо с перебором длин следующего числа; приём с «последним слагаемым» (`total - last + last*cur`) реализует приоритет умножения без скобок.
 * - Leading zeros: если цифра в начале числа — `'0'`, разрешена только длина 1 (сама `"0"`), иначе `break`.
 * - `long` для `total`/`last`/`cur` страхует от переполнения (числа до 10^10, произведения до ~10^19).
 * - Сложность: время O(4^n · n) (n ≤ 10, перебор позиций и трёх операторов + сборка строк), память O(n) на стек рекурсии (без учёта вывода).
 * - Известная техника из разбора LeetCode 282, без подглядывания в код — стандартный паттерн «backtracking с last-term».
 */
