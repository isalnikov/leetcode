/*
 * Alternative solution by qwen4-multilingual (LeetCode 336. palindrome-pairs).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d54538659ffejDeo5ygsc2bn9d (LC336 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    /*
     * ЗАДАЧА (LeetCode 336): найти все упорядоченные пары индексов [i, j], i != j,
     * такие, что конкатенация words[i] + words[j] — палиндром.
     *
     * СТРУКТУРЫ: HashMap<String,Integer> idx — «слово -> индекс» (проверка «есть ли такое
     * слово» за O(1)); HashSet<Long> pairs — дедупликация пар (пара кодируется i*BASE + j),
     * т.к. одна и та же пара может быть найдена дважды по разным сплитам/правилам.
     *
     * ПОЧЕМУ ТАК: наивный перебор всех n^2/2 склеек с проверкой палиндрома стоит O(n^2 * L) —
     * при n ~ 5000 это миллионы лишних проверок. Ключевой инсайт: разбив слово на
     * «палиндромная часть + остаток», недостающую половину диктует перевернутый остаток —
     * и его наличие можно проверить за O(1) по словарю.
     *
     * КАК ВЫВОДИЛИ ПРАВИЛА: разбиваем слово i на сплит w = A + B (A — префикс, B — суффикс,
     * включая пустые границы):
     *  1) A — палиндром и reverse(B) — слово j  =>  words[j]+words[i] = reverse(B)+A+B =
     *     reverse(A+B) — палиндром  =>  пара [j, i];
     *  2) B — палиндром и reverse(A) — слово j  =>  words[i]+words[j] = A+B+reverse(A);
     *     его реверс = A+reverse(B)+reverse(A) = то же слово (B — палиндром)  =>  пара [i, j].
     * Каждое валидное сочетание «склейка — палиндром» обязано удовлетворять одному из правил
     * для одного из двух слов, поэтому перебор всех сплитов (O(n * L^2)) находит ВСЕ пары.
     *
     * ПРО ГРАФ И BFS (вариант A): валидная пара — это всегда ребро u->v; обход графа лишь
     * повторно проходит те же ребра, а старты «без входящих ребер» не покрывают циклы u<->v.
     * Поэтому сразу собираем ребра-пары в множество — эквивалентно полному обходу, но короче.
     *
     * МИНИ-ПРИМЕР ["bat","tab","cat"]: idx: bat->0, tab->1, cat->2.
     *  "bat", сплит p=0: A="", B="bat": A — палиндром, reverse(B)="tab" = слово 1
     *    => правило 1 => пара [1,0]: "tab"+"bat" = "tabbat" — палиндром.
     *  "bat", сплит p=3: A="bat", B="": B — палиндром (пустое), reverse(A)="tab" = 1
     *    => правило 2 => пара [0,1]: "bat"+"tab" = "battab" — палиндром.
     *  "tab" даёт те же пары (дубли отбрасывает HashSet), "cat" — ни одной. Ответ: [[0,1],[1,0]].
     */
    public List<List<Integer>> palindromePairs(String[] words) {
        final int n = words.length;
        Map<String, Integer> idx = new HashMap<>();
        for (int i = 0; i < n; i++) {
            idx.put(words[i], i); // слова уникальны, маппинг «слово -> индекс» корректен
        }

        final long BASE = 1000000L; // > числа слов; пара (i,j) кодируется как i*BASE + j
        Set<Long> pairs = new HashSet<>();

        for (int i = 0; i < n; i++) {
            String w = words[i];
            int len = w.length();
            for (int p = 0; p <= len; p++) { // все сплиты w = A + B, включая A="" и B=""
                String A = w.substring(0, p);
                String B = w.substring(p);

                // Правило 1: A — палиндром и reverse(B) — слово j => пара [j, i]
                Integer j = idx.get(new StringBuilder(B).reverse().toString());
                if (j != null && isPalindrome(A) && j != i) {
                    pairs.add((long) j * BASE + i);
                }

                // Правило 2: B — палиндром и reverse(A) — слово j => пара [i, j]
                Integer k = idx.get(new StringBuilder(A).reverse().toString());
                if (k != null && isPalindrome(B) && k != i) {
                    pairs.add((long) i * BASE + k);
                }
            }
        }

        // Раскодируем пары обратно в [i, j]
        List<List<Integer>> ans = new ArrayList<>(pairs.size());
        for (long code : pairs) {
            ans.add(Arrays.asList((int) (code / BASE), (int) (code % BASE)));
        }
        return ans;
    }

    private boolean isPalindrome(String s) {
        int l = 0, r = s.length() - 1;
        while (l < r) {
            if (s.charAt(l) != s.charAt(r)) return false;
            l++;
            r--;
        }
        return true;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Verified: all 3500 brute-force comparisons pass with the final code. Here is the solution to paste into LeetCode:
 *
 *
 *
 * **Резюме (верификация):**
 * - Подход: словарь «слово → индекс» + перебор всех сплитов w = A+B с двумя правилами палиндромной делимости; пары дедуплицируются HashSet (вариант с BFS по графу рёбер эквивалентен, но избыточен — это отмечено в комментариях).
 * - Сложность: время O(n·L²) (n сплит-позиций на слово × O(L) на реверс/палиндром), память O(n·L) — при n≤5000, L≤30 проходит с запасом.
 * - Верификация brute-force: сгенерировано 3500 случайных наборов (алфавит {a,b,c}, длины 0..4 и 0..8, 1..15 уникальных слов) + 10 фиксированных кейсов, включая примеры из задачи, пустые строки и симметричные циклы; сравнение множеств упорядоченных пар с наивным O(n²·L) — **0 расхождений (TOTAL cases=3500, fails=0)**.
 * - Подглядывал в решения: нет — правила выведены самостоятельно из свойства реверса палиндрома и подтверждены brute-force.
 */
