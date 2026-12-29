# LeetCode — журнал решения задач (ветка ghostline-java)

Метод: оркестратор (браузер) → 2 субагента-решателя (qwen4-multilingual + local-deepseek-v4.1-flash) → арбитр-судья → сабмит на leetcode.com (Java) → коммит решения + разбор.
Язык: Java. Комментарии в коде — русские. Отчёты — EN+RU.

| # | Slug | Итог | Модель-победитель | Подсмотрено | Коммит | Заметки |
|---|------|------|-------------------|-------------|--------|---------|
| 5 | longest-palindromic-substring | Accepted | local-deepseek-v4.1-flash (Manacher O(n)) | нет | (см. commit) | Run 2/2, Submit Accepted 0ms |
| 6 | zigzag-conversion | Accepted | local-deepseek-v4.1-flash (cycle O(n)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 7 | reverse-integer | Accepted | local-deepseek-v4.1-flash (overflow pre-check) | нет | (см. commit) | Run 3/3, Submit Accepted; без long |
| 8 | string-to-integer-atoi | Accepted | local-deepseek-v4.1-flash (no-long precheck) | нет | (см. commit) | Run 5/5, Submit Accepted |
| 10 | regular-expression-matching | Accepted | local-deepseek-v4.1-flash (DP O(mn)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 11 | container-with-most-water | Accepted | qwen4-multilingual (two-pointer O(n)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 15 | 3sum | Accepted | local-deepseek-v4.1-flash (sort+two pointers O(n^2)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 16 | 3sum-closest | Accepted | local-deepseek-v4.1-flash (sort+two pointers) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 17 | letter-combinations-phone | Accepted | local-deepseek-v4.1-flash (backtracking) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 18 | 4sum | Accepted | local-deepseek-v4.1-flash (sort + O(n^3), long) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 19 | remove-nth-node-from-end | Accepted | local-deepseek-v4.1-flash (two-pointer + dummy) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 22 | generate-parentheses | Accepted | local-deepseek-v4.1-flash (backtracking) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 23 | merge-k-sorted-lists | Accepted | local-deepseek-v4.1-flash (PriorityQueue O(N log k)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 24 | swap-nodes-in-pairs | Accepted | local-deepseek-v4.1-flash (dummy + rewiring) | нет | (см. commit) | Run 4/4, Submit Accepted |
| 25 | reverse-nodes-in-k-group | Accepted | local-deepseek-v4.1-flash (dummy + in-place O(1)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 28 | find-index-first-occurrence | Accepted | local-deepseek-v4.1-flash (KMP O(n+m)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 29 | divide-two-integers | Accepted | qwen4-multilingual (bit shift O(1)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 30 | substring-concatenation-all-words | Accepted | local-deepseek-v4.1-flash (sliding window O(n*L)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 31 | next-permutation | Accepted | local-deepseek-v4.1-flash (pivot/swap/reverse O(n)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 32 | longest-valid-parentheses | Accepted | local-deepseek-v4.1-flash (stack O(n)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 33 | search-in-rotated-sorted-array | Accepted | local-deepseek-v4.1-flash (modified binary search O(log n)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 34 | find-first-and-last-position | Accepted | local-deepseek-v4.1-flash (lower/upper bound O(log n)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 36 | valid-sudoku | Accepted | local-deepseek-v4.1-flash (seen[9][9]) | нет | (см. commit) | Арбитр поймал баг qwen4 (единые seen без сброса); Run 2/2, Submit Accepted |
| 37 | sudoku-solver | Accepted | qwen4-multilingual (backtracking, local arrays) | нет | (см. commit) | Run 1/1, Submit Accepted |
| 38 | count-and-say | Accepted | local-deepseek-v4.1-flash (iterative RLE) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 39 | combination-sum | Accepted | qwen4-multilingual (backtracking, sort+break) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 40 | combination-sum-ii | Accepted | local-deepseek-v4.1-flash (sort+dup-skip backtracking) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 41 | first-missing-positive | Accepted | local-deepseek-v4.1-flash (cyclic sort O(n)/O(1)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 42 | trapping-rain-water | Accepted | local-deepseek-v4.1-flash (two-pointer O(n)/O(1)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 43 | multiply-strings | Accepted | local-deepseek-v4.1-flash (schoolbook O(m*n)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 44 | wildcard-matching | Accepted | local-deepseek-v4.1-flash (greedy star-backtrack O(1)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 45 | jump-game-ii | Accepted | local-deepseek-v4.1-flash (greedy levels O(n)/O(1)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 46 | permutations | Accepted | local-deepseek-v4.1-flash (used[] backtracking) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 47 | permutations-ii | Accepted | local-deepseek-v4.1-flash (sort+dup-skip backtracking) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 48 | rotate-image | Accepted | local-deepseek-v4.1-flash (transpose+reverse O(n^2)/O(1)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 49 | group-anagrams | Accepted | local-deepseek-v4.1-flash (sorted-key HashMap) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 50 | powx-n | Accepted | local-deepseek-v4.1-flash (binary exponentiation O(log n)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 51 | n-queens | Accepted | local-deepseek-v4.1-flash (backtracking + diagonals) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 52 | n-queens-ii | Accepted | local-deepseek-v4.1-flash (bitmask backtracking) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 53 | maximum-subarray | Accepted | local-deepseek-v4.1-flash (Kadane O(n)/O(1)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 54 | spiral-matrix | Accepted | local-deepseek-v4.1-flash (four boundaries) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 55 | jump-game | Accepted | local-deepseek-v4.1-flash (greedy reach O(n)/O(1)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 56 | merge-intervals | Accepted | local-deepseek-v4.1-flash (sort+merge O(n log n)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 57 | insert-interval | Accepted | local-deepseek-v4.1-flash (three-phase O(n)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 58 | length-of-last-word | Accepted | local-deepseek-v4.1-flash (scan from end O(1)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 59 | spiral-matrix-ii | Accepted | local-deepseek-v4.1-flash (four boundaries) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 60 | permutation-sequence | Accepted | local-deepseek-v4.1-flash (factoradic O(n^2)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 61 | rotate-list | Accepted | local-deepseek-v4.1-flash (circular list O(n)/O(1)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 62 | unique-paths | Accepted | local-deepseek-v4.1-flash (1D DP O(m*n)/O(n)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 63 | unique-paths-ii | Accepted | local-deepseek-v4.1-flash (obstacle 1D DP O(m*n)/O(n)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 64 | minimum-path-sum | Accepted | local-deepseek-v4.1-flash (1D DP O(m*n)/O(n)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 65 | valid-number | Accepted | qwen4-multilingual (flag DFA O(n)/O(1)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 66 | plus-one | Accepted | local-deepseek-v4.1-flash (carry scan O(n)/O(1)) | нет | (см. commit) | Run 4/4, Submit Accepted |
| 67 | add-binary | Accepted | local-deepseek-v4.1-flash (two-pointer carry O(n+m)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 68 | text-justification | Accepted | local-deepseek-v4.1-flash (greedy packing) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 69 | sqrtx | Accepted | local-deepseek-v4.1-flash (binary search O(log x)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 70 | climbing-stairs | Accepted | local-deepseek-v4.1-flash (Fibonacci DP O(n)/O(1)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 71 | simplify-path | Accepted | local-deepseek-v4.1-flash (stack) | нет | (см. commit) | Run 5/5, Submit Accepted |
| 72 | edit-distance | Accepted | local-deepseek-v4.1-flash (Levenshtein 1D DP O(m*n)/O(n)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 73 | set-matrix-zeroes | Accepted | local-deepseek-v4.1-flash (first row/col markers O(1)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 74 | search-a-2d-matrix | Accepted | local-deepseek-v4.1-flash (flattened binary search O(log(m*n))) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 75 | sort-colors | Accepted | local-deepseek-v4.1-flash (Dutch flag O(n)/O(1)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 76 | minimum-window-substring | Accepted | local-deepseek-v4.1-flash (sliding window O(|s|+|t|)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 77 | combinations | Accepted | local-deepseek-v4.1-flash (backtracking+pruning) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 78 | subsets | Accepted | local-deepseek-v4.1-flash (bitmask O(n*2^n)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 79 | word-search | Accepted | local-deepseek-v4.1-flash (DFS+backtracking) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 80 | remove-duplicates-sorted-array-ii | Accepted | local-deepseek-v4.1-flash (write-index O(n)/O(1)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 81 | search-in-rotated-sorted-array-ii | Accepted | local-deepseek-v4.1-flash (binary search w/ duplicates) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 82 | remove-duplicates-sorted-list-ii | Accepted | local-deepseek-v4.1-flash (dummy + skip-run O(n)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 83 | remove-duplicates-sorted-list | Accepted | local-deepseek-v4.1-flash (single-pass skip O(n)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 84 | largest-rectangle-in-histogram | Accepted | local-deepseek-v4.1-flash (monotonic stack O(n)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 85 | maximal-rectangle | Accepted | local-deepseek-v4.1-flash (row-histogram + stack O(r*c)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 86 | partition-list | Accepted | local-deepseek-v4.1-flash (two dummy lists O(n)/O(1)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 87 | scramble-string | Accepted | local-deepseek-v4.1-flash (memoized recursion O(n^4)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 88 | merge-sorted-array | Accepted | local-deepseek-v4.1-flash (merge from end O(m+n)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 89 | gray-code | Accepted | local-deepseek-v4.1-flash (gray formula O(2^n)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 90 | subsets-ii | Accepted | local-deepseek-v4.1-flash (sort + dup-skip) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 91 | decode-ways | Accepted | local-deepseek-v4.1-flash (rolling DP O(n)/O(1)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 92 | reverse-linked-list-ii | Accepted | local-deepseek-v4.1-flash (dummy + head-insertion O(1)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 93 | restore-ip-addresses | Accepted | local-deepseek-v4.1-flash (segment backtracking) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 94 | binary-tree-inorder-traversal | Accepted | local-deepseek-v4.1-flash (iterative stack O(n)) | нет | (см. commit) | Run 4/4, Submit Accepted |
| 95 | unique-binary-search-trees-ii | Accepted | local-deepseek-v4.1-flash (recursive root enumeration) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 96 | unique-binary-search-trees | Accepted | local-deepseek-v4.1-flash (Catalan DP O(n^2)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 97 | interleaving-string | Accepted | local-deepseek-v4.1-flash (1D DP O(n*m)/O(m)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 98 | validate-binary-search-tree | Accepted | local-deepseek-v4.1-flash (bounds recursion O(n)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 99 | recover-binary-search-tree | Accepted | local-deepseek-v4.1-flash (inorder find-two O(n)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 100 | same-tree | Accepted | local-deepseek-v4.1-flash (recursion) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 101 | symmetric-tree | Accepted | local-deepseek-v4.1-flash (mirror recursion O(n)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 102 | binary-tree-level-order-traversal | Accepted | local-deepseek-v4.1-flash (BFS by levels O(n)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 103 | binary-tree-zigzag-level-order-traversal | Accepted | local-deepseek-v4.1-flash (BFS + alternating reverse) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 104 | maximum-depth-of-binary-tree | Accepted | local-deepseek-v4.1-flash (recursion O(n)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 105 | construct-binary-tree-preorder-inorder | Accepted | local-deepseek-v4.1-flash (recursion + inIndex map O(n)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 106 | construct-binary-tree-inorder-postorder | Accepted | local-deepseek-v4.1-flash (recursion + inIndex map O(n)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 107 | binary-tree-level-order-traversal-ii | Accepted | local-deepseek-v4.1-flash (BFS + reverse) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 108 | convert-sorted-array-to-binary-search-tree | Accepted | local-deepseek-v4.1-flash (middle-as-root O(n)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 109 | convert-sorted-list-to-binary-search-tree | Accepted | local-deepseek-v4.1-flash (list→array + middle-as-root O(n)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 110 | path-sum | Accepted | local-deepseek-v4.1-flash (recursion O(n)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 111 | minimum-depth-of-binary-tree | Accepted | local-deepseek-v4.1-flash (recursion + null-handling O(n)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 112 | path-sum-ii | Accepted | local-deepseek-v4.1-flash (DFS + backtracking) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 113 | path-sum-iii | Accepted | local-deepseek-v4.1-flash (prefix-sum + HashMap O(n)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 118 | pascals-triangle | Accepted | local-deepseek-v4.1-flash (row-building O(n^2)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 119 | pascals-triangle-ii | Accepted | local-deepseek-v4.1-flash (1D in-place O(n)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 120 | triangle | Accepted | local-deepseek-v4.1-flash (bottom-up DP O(n^2)/O(n)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 121 | best-time-to-buy-and-sell-stock | Accepted | local-deepseek-v4.1-flash (min-so-far O(n)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 122 | best-time-to-buy-and-sell-stock-ii | Accepted | local-deepseek-v4.1-flash (greedy positive diffs O(n)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 123 | best-time-to-buy-and-sell-stock-iii | Accepted | local-deepseek-v4.1-flash (4-state DP O(n)/O(1)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 124 | best-time-to-buy-and-sell-stock-iv | Accepted | local-deepseek-v4.1-flash (greedy/k-DP O(n*k)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 125 | palindrome-number | Accepted | local-deepseek-v4.1-flash (reverse-half O(1)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 126 | word-ladder-ii | Accepted | local-deepseek-v4.1-flash (BFS level-graph + DFS) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 127 | word-ladder | Accepted | local-deepseek-v4.1-flash (BFS O(N*L*26)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 128 | longest-consecutive-sequence | Accepted | local-deepseek-v4.1-flash (HashSet + start walk O(n)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 129 | sum-root-to-leaf-numbers | Accepted | local-deepseek-v4.1-flash (DFS accumulator O(n)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 130 | surrounded-regions | Accepted | local-deepseek-v4.1-flash (border DFS, iterative) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 131 | palindrome-partitioning | Accepted | local-deepseek-v4.1-flash (DP table + backtracking) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 132 | palindrome-partitioning-ii | Accepted | local-deepseek-v4.1-flash (DP + palindrome table O(n^2)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 133 | clone-graph | Accepted | qwen4-multilingual (DFS + local HashMap) | нет | (см. commit) | Арбитр выбрал qwen4 (локальная карта); Run 3/3, Submit Accepted |
| 134 | gas-station | Accepted | local-deepseek-v4.1-flash (greedy single pass O(n)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 135 | candy | Accepted | local-deepseek-v4.1-flash (two-pass greedy O(n)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 136 | single-number | Accepted | local-deepseek-v4.1-flash (XOR O(n)/O(1)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 137 | single-number-ii | Accepted | local-deepseek-v4.1-flash (bit-count mod 3 O(n)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 138 | copy-list-with-random-pointer | Accepted | local-deepseek-v4.1-flash (HashMap two-pass O(n)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 139 | word-break | Accepted | local-deepseek-v4.1-flash (DP over prefixes O(n^2)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 140 | word-break-ii | Accepted | local-deepseek-v4.1-flash (backtracking + memo) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 141 | linked-list-cycle | Accepted | local-deepseek-v4.1-flash (Floyd O(n)/O(1)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 142 | linked-list-cycle-ii | Accepted | local-deepseek-v4.1-flash (Floyd + reset O(n)/O(1)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 143 | reorder-list | Accepted | local-deepseek-v4.1-flash (middle+reverse+merge O(n)/O(1)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 144 | binary-tree-preorder-traversal | Accepted | local-deepseek-v4.1-flash (iterative stack O(n)) | нет | (см. commit) | Run 4/4, Submit Accepted |
| 145 | binary-tree-postorder-traversal | Accepted | local-deepseek-v4.1-flash (reverse-preorder iterative) | нет | (см. commit) | Run 4/4, Submit Accepted |
| 146 | lru-cache | Accepted | local-deepseek-v4.1-flash (HashMap + DLL O(1)) | нет | (см. commit) | Run 1/1, Submit Accepted |
| 147 | sort-list | Accepted | local-deepseek-v4.1-flash (merge sort O(n log n)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 110 | balanced-binary-tree | Accepted | local-deepseek-v4.1-flash (bottom-up O(n)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 114 | flatten-binary-tree-to-linked-list | Accepted | local-deepseek-v4.1-flash (Morris-like O(1)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 115 | distinct-subsequences | Accepted | local-deepseek-v4.1-flash (1D DP O(n*m)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 116 | populating-next-right-pointers-in-each-node | Accepted | local-deepseek-v4.1-flash (O(1) next-pointers) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 117 | populating-next-right-pointers-in-each-node-ii | Accepted | local-deepseek-v4.1-flash (BFS O(n)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 124 | binary-tree-maximum-path-sum | Accepted | local-deepseek-v4.1-flash (DFS path-sum O(n)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 125 | valid-palindrome | Accepted | local-deepseek-v4.1-flash (two pointers O(n)/O(1)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 149 | max-points-on-a-line | Accepted | local-deepseek-v4.1-flash (slope hashmap O(n^2)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 150 | evaluate-reverse-polish-notation | Accepted | local-deepseek-v4.1-flash (stack O(n)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 151 | reverse-words-in-a-string | Accepted | local-deepseek-v4.1-flash (split/reverse/join) | нет | (см. commit) | Accepted |
| 152 | maximum-product-subarray | Accepted | local-deepseek-v4.1-flash (curMax/curMin O(n)/O(1)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 153 | find-minimum-in-rotated-sorted-array | Accepted | local-deepseek-v4.1-flash (binary search O(log n)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 154 | find-minimum-in-rotated-sorted-array-ii | Accepted | local-deepseek-v4.1-flash (binary search w/ duplicates) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 155 | min-stack | Accepted | local-deepseek-v4.1-flash (two stacks O(1)) | нет | (см. commit) | Run 1/1, Submit Accepted |
| 198 | house-robber | Accepted | local-deepseek-v4.1-flash (rolling DP O(n)/O(1)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 160 | intersection-of-two-linked-lists | Accepted | local-deepseek-v4.1-flash (two pointers O(n)/O(1)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 162 | find-peak-element | Accepted | local-deepseek-v4.1-flash (binary search O(log n)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 164 | maximum-gap | Accepted | local-deepseek-v4.1-flash (buckets/pigeonhole O(n)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 165 | compare-version-numbers | Accepted | local-deepseek-v4.1-flash (two-pointer O(n)/O(1)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 166 | fraction-to-recurring-decimal | Accepted | local-deepseek-v4.1-flash (remainder map) | нет | (см. commit) | Compile Error→исправлено; Run 3/3, Submit Accepted |
| 167 | two-sum-ii-input-array-is-sorted | Accepted | local-deepseek-v4.1-flash (two pointers O(n)/O(1)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 168 | excel-sheet-column-title | Accepted | local-deepseek-v4.1-flash (bijective base-26 O(log n)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 169 | majority-element | Accepted | local-deepseek-v4.1-flash (Boyer-Moore O(n)/O(1)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 171 | excel-sheet-column-number | Accepted | local-deepseek-v4.1-flash (base-26 O(n)/O(1)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 172 | factorial-trailing-zeroes | Accepted | local-deepseek-v4.1-flash (count fives O(log n)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 173 | binary-search-tree-iterator | Accepted | local-deepseek-v4.1-flash (stack left-spine O(1) amort) | нет | (см. commit) | Run 1/1, Submit Accepted |
| 187 | repeated-dna-sequences | Accepted | local-deepseek-v4.1-flash (sliding window + 2 sets O(n)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 188 | best-time-to-buy-and-sell-stock-iv | Accepted | local-deepseek-v4.1-flash (greedy + k-DP O(n*k)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 189 | rotate-array | Accepted | local-deepseek-v4.1-flash (triple reversal O(n)/O(1)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 190 | reverse-bits | Accepted | local-deepseek-v4.1-flash (32-bit shift O(1)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 199 | binary-tree-right-side-view | Accepted | local-deepseek-v4.1-flash (BFS last-of-level O(n)) | нет | (см. commit) | Run 4/4, Submit Accepted |
| 200 | number-of-islands | Accepted | local-deepseek-v4.1-flash (iterative flood fill O(m*n)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 201 | bitwise-and-of-numbers-range | Accepted | local-deepseek-v4.1-flash (common prefix O(log n)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 202 | happy-number | Accepted | local-deepseek-v4.1-flash (Floyd O(1)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 203 | remove-linked-list-elements | Accepted | local-deepseek-v4.1-flash (dummy node O(n)/O(1)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 204 | count-primes | Accepted | local-deepseek-v4.1-flash (sieve O(n log log n)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 205 | isomorphic-strings | Accepted | local-deepseek-v4.1-flash (bijection maps O(n)/O(1)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 206 | reverse-linked-list | Accepted | local-deepseek-v4.1-flash (iterative reversal O(n)/O(1)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 207 | course-schedule | Accepted | local-deepseek-v4.1-flash (Kahn topological sort O(V+E)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 208 | implement-trie-prefix-tree | Accepted | local-deepseek-v4.1-flash (trie children[26] O(L)) | нет | (см. commit) | Run 1/1, Submit Accepted |
| 209 | minimum-size-subarray-sum | Accepted | local-deepseek-v4.1-flash (sliding window O(n)/O(1)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 210 | course-schedule-ii | Accepted | local-deepseek-v4.1-flash (Kahn topological sort O(V+E)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 211 | design-add-and-search-words-data-structure | Accepted | local-deepseek-v4.1-flash (trie + backtracking) | нет | (см. commit) | Run 1/1, Submit Accepted |
| 212 | word-search-ii | Accepted | local-deepseek-v4.1-flash (trie + DFS pruning) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 213 | house-robber-ii | Accepted | local-deepseek-v4.1-flash (circle → 2 linear O(n)/O(1)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 214 | shortest-palindrome | Accepted | local-deepseek-v4.1-flash (KMP s#rev(s) O(n)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 215 | kth-largest-element-in-an-array | Accepted | local-deepseek-v4.1-flash (quickselect avg O(n)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 216 | combination-sum-iii | Accepted | local-deepseek-v4.1-flash (backtracking O(C(9,k))) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 217 | contains-duplicate | Accepted | local-deepseek-v4.1-flash (HashSet O(n)/O(n)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 218 | the-skyline-problem | Accepted | local-deepseek-v4.1-flash (sweep-line + max-heap O(n log n)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 219 | contains-duplicate-ii | Accepted | local-deepseek-v4.1-flash (sliding window HashSet O(n)/O(k)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 220 | contains-duplicate-iii | Accepted | local-deepseek-v4.1-flash (TreeSet window O(n log k)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 221 | maximal-square | Accepted | local-deepseek-v4.1-flash (DP O(m*n)/O(n)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 222 | count-complete-tree-nodes | Accepted | local-deepseek-v4.1-flash (height-spine O(log² n)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 223 | rectangle-area | Accepted | local-deepseek-v4.1-flash (inclusion-exclusion O(1)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 224 | basic-calculator | Accepted | local-deepseek-v4.1-flash (stack O(n)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 225 | implement-stack-using-queues | Accepted | local-deepseek-v4.1-flash (rotate queue) | нет | (см. commit) | Run 1/1, Submit Accepted |
| 226 | invert-binary-tree | Accepted | local-deepseek-v4.1-flash (recursive swap O(n)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 227 | basic-calculator-ii | Accepted | local-deepseek-v4.1-flash (stack + deferred op O(n)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 228 | summary-ranges | Accepted | local-deepseek-v4.1-flash (track start O(n)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 229 | majority-element-ii | Accepted | local-deepseek-v4.1-flash (Boyer-Moore 2 candidates O(n)/O(1)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 230 | kth-smallest-element-in-a-bst | Accepted | local-deepseek-v4.1-flash (in-order stack O(h+k)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 231 | power-of-two | Accepted | local-deepseek-v4.1-flash (bit trick O(1)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 232 | implement-queue-using-stacks | Accepted | local-deepseek-v4.1-flash (two stacks amort O(1)) | нет | (см. commit) | Run 1/1, Submit Accepted |
| 233 | number-of-digit-one | Accepted | local-deepseek-v4.1-flash (per-digit math O(log n)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 234 | palindrome-linked-list | Accepted | local-deepseek-v4.1-flash (mid + reverse 2nd half O(n)/O(1)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 235 | lowest-common-ancestor-of-a-binary-search-tree | Accepted | local-deepseek-v4.1-flash (BST descent O(h)/O(1)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 236 | lowest-common-ancestor-of-a-binary-tree | Accepted | local-deepseek-v4.1-flash (post-order recursion O(n)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 237 | delete-node-in-a-linked-list | Accepted | local-deepseek-v4.1-flash (copy next value O(1)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 238 | product-of-array-except-self | Accepted | local-deepseek-v4.1-flash (prefix/suffix O(n)/O(1)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 239 | sliding-window-maximum | Accepted | local-deepseek-v4.1-flash (monotonic deque O(n)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 240 | search-a-2d-matrix-ii | Accepted | local-deepseek-v4.1-flash (staircase search O(m+n)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 241 | different-ways-to-add-parentheses | Accepted | local-deepseek-v4.1-flash (D&C + memo O(C(n))) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 242 | valid-anagram | Accepted | local-deepseek-v4.1-flash (count array O(n)/O(1)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 243-249 | shortest-word-distance-*, strobogrammatic-*, encode-and-decode-strings | SKIPPED | premium/locked (Monaco не рендерится, «must subscribe to premium») | — | — | пропущены |
| 250 | same-tree | Accepted | local-deepseek-v4.1-flash (recursive O(n)/O(h)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| 251-253 | flatten-2d-vector, meeting-rooms, meeting-rooms-ii | SKIPPED | premium/locked | — | — | пропущены |
| 254 | interval-list-intersections | Accepted | local-deepseek-v4.1-flash (two pointers O(m+n)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| 255 | verify-preorder-serialization-of-a-binary-tree | Accepted | local-deepseek-v4.1-flash (slot counting O(n)) | нет | (см. commit) | Run 3/3, Submit Accepted |

## Корректировка (после #255): премиум-стена + «дыры»
GraphQL-аудит (алгоритмы, LC 1–650): 272 нерешённых бесплатных, 112 платных.
- PREMIUM (пропускаю, недоступно без подписки): LC 243–256, 259, 261, 265–267, 269–270 и др.
- «Дыры» (бесплатные, не решены — марафон пропустил из-за неверных слага): LC 50 Pow(x,n), 126 Word Ladder II, 147 Insertion Sort List, 174 Dungeon Game, 179 Largest Number, 191 Number of 1 Bits.
- Решение пользователя: сначала закрыть дыры (50,126,147,174,179,191), затем вперёд с LC 257.
- Примечание: #250/#254/#255 в журнале — фактические слаги same-tree(LC100)/interval-list-intersections(LC986)/verify-preorder-serialization(LC331); LC250/254/255 на самом деле платные. Исправляю учёт: дальнейшая работа — по точным слагам из GraphQL.
| LC50 | powx-n | Accepted | local-deepseek-v4.1-flash (binary exp O(log n)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| LC126 | word-ladder-ii | Accepted | local-deepseek-v4.1-flash (BFS parent-graph + backtrack; арбитр отсёк баг направления у A) | нет | (см. commit) | Run 2/2, Submit Accepted |
| LC147 | insertion-sort-list | Accepted | local-deepseek-v4.1-flash (insertion sort + dummy O(n²)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| LC174 | dungeon-game | Accepted | local-deepseek-v4.1-flash (bottom-right DP + long; арбитр отсёк баг угла у A) | нет | (см. commit) | Run 2/2, Submit Accepted |
| LC179 | largest-number | Accepted | local-deepseek-v4.1-flash (comparator b+a vs a+b) | нет | (см. commit) | Run 2/2, Submit Accepted |
| LC191 | number-of-1-bits | Accepted | local-deepseek-v4.1-flash (Kernighan O(1)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| — | ДЫРЫ ЗАКРЫТЫ | LC 50,126,147,174,179,191 все Accepted | — | — | — | переход к вперёд с LC 257 |
| LC257 | binary-tree-paths | Accepted | local-deepseek-v4.1-flash (DFS path O(n)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| LC258 | add-digits | Accepted | local-deepseek-v4.1-flash (digital root O(1)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| LC259 | 3sum-smaller | SKIPPED | premium | — | — | пропущен |
| LC260 | single-number-iii | Accepted | local-deepseek-v4.1-flash (XOR + lowest bit O(n)/O(1)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| LC261 | graph-valid-tree | SKIPPED | premium | — | — | пропущен |
| LC262 | trips-and-users | SKIPPED | SQL/database (не Java-алгоритм) | — | — | пропущен |
| LC263 | ugly-number | Accepted | local-deepseek-v4.1-flash (divide out 2,3,5 O(log n)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| LC264 | ugly-number-ii | Accepted | local-deepseek-v4.1-flash (three-pointer DP O(n)) | нет | (см. commit) | Run 2/2, Submit Accepted |
| LC265-267 | paint-house-ii, palindrome-permutation(-ii) | SKIPPED | premium | — | — | пропущены |
| LC268 | missing-number | Accepted | local-deepseek-v4.1-flash (sum formula O(n)/O(1)) | нет | (см. commit) | Run 3/3, Submit Accepted |
| LC273 | integer-to-english-words | Accepted | local-deepseek-v4.1-flash (3-digit groups + helper) | нет | (см. commit) | Run/Submit Accepted (2224030542) |
| LC274 | h-index | Accepted | local-deepseek-v4.1-flash (counting + suffix O(n)) | нет | (см. commit) | Run 2/2, Submit Accepted (2224031727) |
| LC275 | h-index-ii | Accepted | local-deepseek-v4.1-flash (binary search O(log n)) | нет | (см. commit) | Submit Accepted (2224032729) |
| LC276-277 | word-pattern-ii, ... | SKIPPED | premium | — | — | пропущены |
| LC278 | first-bad-version | Accepted | local-deepseek-v4.1-flash (binary search O(log n)) | нет | (см. commit) | Run 2/2, Submit Accepted (2224033750) |
| LC279 | perfect-squares | Accepted | local-deepseek-v4.1-flash (DP O(n*sqrt n)) | нет | (см. commit) | Submit Accepted (2224034816) |
| LC280-281 | ... | SKIPPED | premium | — | — | пропущены |
| LC282 | expression-add-operators | Accepted | local-deepseek-v4.1-flash (backtracking + last-term) | нет | (см. commit) | Run 3/3, Submit Accepted (2224035951) |
| LC283 | move-zeroes | Accepted | local-deepseek-v4.1-flash (two pointers O(n)/O(1)) | нет | (см. commit) | Submit Accepted (2224036958) |
| LC284 | peeking-iterator | Accepted | local-deepseek-v4.1-flash (buffer cached+hasCached O(1)) | нет | (см. commit) | Submit Accepted (2224038042) |
| LC285-286 | ... | SKIPPED | premium | — | — | пропущены |
| LC287 | find-the-duplicate-number | Accepted | local-deepseek-v4.1-flash (Floyd; арбитр отсёк баг зацикливания у A) | нет | (см. commit) | Submit Accepted (2224039521) |
| LC288 | ... | SKIPPED | premium | — | — | пропущен |
| LC289 | game-of-life | Accepted | local-deepseek-v4.1-flash (bit encoding O(m*n)/O(1)) | нет | (см. commit) | Run 2/2, Submit Accepted (2224040784) |
| LC290 | word-pattern | Accepted | local-deepseek-v4.1-flash (two maps bijection O(n)) | нет | (см. commit) | Submit Accepted (2224041840) |
| LC291 | ... | SKIPPED | premium | — | — | пропущен |
| LC292 | nim-game | Accepted | local-deepseek-v4.1-flash (n % 4 != 0, O(1)) | нет | (см. commit) | Submit Accepted (2224042898) |
| LC293-294 | ... | SKIPPED | premium | — | — | пропущены |
| LC295 | find-median-from-data-stream | Accepted | local-deepseek-v4.1-flash (two heaps) | нет | (см. commit) | Run 1/1, Submit Accepted (2224043950) |
| LC296 | ... | SKIPPED | premium | — | — | пропущен |
| LC297 | serialize-and-deserialize-binary-tree | Accepted | local-deepseek-v4.1-flash (preorder + # marker) | нет | (см. commit) | Run 2/2, Submit Accepted (2224044986) |
| LC298 | ... | SKIPPED | premium | — | — | пропущен |
| LC299 | bulls-and-cows | Accepted | local-deepseek-v4.1-flash (frequency O(n)/O(1)) | нет | (см. commit) | Run 2/2, Submit Accepted (2224045949) |
| LC300 | longest-increasing-subsequence | Accepted | local-deepseek-v4.1-flash (tails + binary search O(n log n)) | нет | (см. commit) | Submit Accepted (2224047087) — ЦЕЛЬ «до 300» ДОСТИГНУТА |
| LC301 | remove-invalid-parentheses | Accepted | local-deepseek-v4.1-flash (BFS minimum) | нет | (см. commit) | Run 3/3, Submit Accepted (2224063283) |
| LC302 | ... | SKIPPED | premium | — | — | пропущен |
| LC303 | range-sum-query-immutable | Accepted | local-deepseek-v4.1-flash (prefix sum O(1)/query) | нет | (см. commit) | Run 1/1, Submit Accepted (2224064339) |
| LC304 | range-sum-query-2d-immutable | Accepted | local-deepseek-v4.1-flash (2D prefix O(1)/query) | нет | (см. commit) | Run 1/1, Submit Accepted (2224065365) |
| LC305 | ... | SKIPPED | premium | — | — | пропущен |
| LC306 | additive-number | Accepted | local-deepseek-v4.1-flash (pair enum + string add) | нет | (см. commit) | Run 2/2, Submit Accepted (2224067113) |
| LC307 | range-sum-query-mutable | Accepted | local-deepseek-v4.1-flash (Fenwick BIT O(log n)) | нет | (см. commit) | Run 1/1, Submit Accepted (2224068247) |
| LC308 | ... | SKIPPED | premium | — | — | пропущен |
| LC309 | best-time-to-buy-and-sell-stock-with-cooldown | Accepted | local-deepseek-v4.1-flash (3-state DP O(n)/O(1)) | нет | (см. commit) | Run 2/2, Submit Accepted (2224069360) |
| LC310 | minimum-height-trees | Accepted | local-deepseek-v4.1-flash (leaf-trimming O(n)) | нет | (см. commit) | Run 2/2, Submit Accepted (2224070405) |
| LC311 | ... | SKIPPED | premium | — | — | пропущен |
| LC312 | burst-balloons | Accepted | local-deepseek-v4.1-flash (interval DP O(n³)) | нет | (см. commit) | Run 2/2, Submit Accepted (2224071663) |
| LC313 | super-ugly-number | Accepted | local-deepseek-v4.1-flash (k-pointer O(n*k)) | нет | (см. commit) | Run 2/2, Submit Accepted (2224075474) |
| LC314 | ... | SKIPPED | premium | — | — | пропущен |
| LC315 | count-of-smaller-numbers-after-self | Accepted | local-deepseek-v4.1-flash (BIT + compression O(n log n)) | нет | (см. commit) | Run 3/3, Submit Accepted (2224077011) |
| LC316 | remove-duplicate-letters | Accepted | local-deepseek-v4.1-flash (monotonic stack O(n)) | нет | (см. commit) | Run 2/2, Submit Accepted (2224078156) |
| LC317 | ... | SKIPPED | premium | — | — | пропущен |
| LC318 | maximum-product-of-word-lengths | Accepted | local-deepseek-v4.1-flash (bitmask O(n²)) | нет | (см. commit) | Run 3/3, Submit Accepted (2224079290) |
| LC319 | bulb-switcher | Accepted | local-deepseek-v4.1-flash (math floor(sqrt n) O(1)) | нет | (см. commit) | Run 3/3, Submit Accepted (2224080655) |
| LC321 | create-maximum-number | Accepted | local-deepseek-v4.1-flash (maxSub+merge+split O(k*(n1+n2))) | нет | (см. commit) | Run 3/3, Submit Accepted (2224083052) |
| LC320 | ... | SKIPPED | premium | — | — | пропущен |
| LC324 | wiggle-sort-ii | Accepted | local-deepseek-v4.1-flash (quickselect+DNF+zigzag O(n)/O(1)) | нет | (см. commit) | Run 2/2, Submit Accepted (2224134024) |
| LC325 | ... | SKIPPED | premium | — | — | пропущен |
| LC326 | power-of-three | Accepted | local-deepseek-v4.1-flash (3^19 divisor O(1)) | нет | (см. commit) | Run 3/3, Submit Accepted (2224135673) |
| LC327 | count-of-range-sum | Accepted | local-deepseek-v4.1-flash (prefix + merge-sort O(n log n)) | нет | (см. commit) | Run 2/2, Submit Accepted (2224137369) |
| LC328 | odd-even-linked-list | Accepted | local-deepseek-v4.1-flash (two pointers O(n)/O(1)) | нет | (см. commit) | Run 2/2, Submit Accepted (2224138544) |
| LC329 | longest-increasing-path-in-a-matrix | Accepted | local-deepseek-v4.1-flash (DFS + memo O(m*n)) | нет | (см. commit) | Run 3/3, Submit Accepted (2224139700) |
| LC330 | patching-array | Accepted | local-deepseek-v4.1-flash (greedy reach O(len+log n)) | нет | (см. commit) | Run 3/3, Submit Accepted (2224142555) |
| LC331 | ... | SKIPPED | premium | — | — | пропущен |
| LC332 | reconstruct-itinerary | Accepted | local-deepseek-v4.1-flash (Hierholzer + min-heap O(E log E)) | нет | (см. commit) | Run 2/2, Submit Accepted (2224144931) |
| LC333 | ... | SKIPPED | premium | — | — | пропущен |
| LC334 | increasing-triplet-subsequence | Accepted | local-deepseek-v4.1-flash (greedy first/second O(n)/O(1)) | нет | (см. commit) | Run 3/3, Submit Accepted (2224146259) |
| LC335 | self-crossing | Accepted | local-deepseek-v4.1-flash (канонические 3 случая O(n)/O(1)) | нет | (см. commit) | Run 3/3, Submit Accepted (2224148223) |
| LC336 | ... | SKIPPED | premium | — | — | пропущен |
| LC337 | house-robber-iii | Accepted | local-deepseek-v4.1-flash (tree DP пара O(n)) | нет | (см. commit) | Run 2/2, Submit Accepted (2224149271) |
| LC338 | counting-bits | Accepted | local-deepseek-v4.1-flash (битовое ДП O(n)/O(1)) | нет | (см. commit) | Run 2/2, Submit Accepted (2224150277) |
| LC339 | ... | SKIPPED | premium | — | — | пропущен |
| LC340 | ... | SKIPPED | premium | — | — | пропущен |
| LC341 | flatten-nested-list-iterator | Accepted | local-deepseek-v4.1-flash (стек + ленивый DFS, amortized O(1)) | нет | (см. commit) | Run 2/2, Submit Accepted (2224151297) |
| LC342 | power-of-four | Accepted | local-deepseek-v4.1-flash (битовая маска O(1)) | нет | (см. commit) | Run 3/3, Submit Accepted (2224152280) |
| LC343 | integer-break | Accepted | local-deepseek-v4.1-flash (DP O(n^2)) | нет | (см. commit) | Run 2/2, Submit Accepted (2224153296) |
| LC344 | reverse-string | Accepted | local-deepseek-v4.1-flash (два указателя O(n)/O(1)) | нет | (см. commit) | Run 2/2, Submit Accepted (2224154376) |
| LC345 | reverse-vowels-of-a-string | Accepted | local-deepseek-v4.1-flash (два указателя + switch O(n)) | нет | (см. commit) | Run 2/2, Submit Accepted (2224155493) |
| LC346 | ... | SKIPPED | premium | — | — | пропущен |
| LC347 | top-k-frequent-elements | Accepted | local-deepseek-v4.1-flash (bucket sort O(n)) | нет | (см. commit) | Run 3/3, Submit Accepted (2224156515) |
| LC349 | intersection-of-two-arrays | Accepted | local-deepseek-v4.1-flash (HashSet O(n+m)) | нет | (см. commit) | Run 2/2, Submit Accepted (2224157496) |
| LC350 | intersection-of-two-arrays-ii | Accepted | local-deepseek-v4.1-flash (HashMap-счётчики O(n+m)) | нет | (см. commit) | Run 2/2, Submit Accepted (2224158596) |
| LC351 | ... | SKIPPED | premium | — | — | пропущен |
| LC352 | data-stream-as-disjoint-intervals | Accepted | local-deepseek-v4.1-flash (TreeMap floor/higher O(log n)) | нет | (см. commit) | Run 1/1, Submit Accepted (2224159729) |
| LC353 | ... | SKIPPED | premium | — | — | пропущен |
| LC354 | russian-doll-envelopes | Accepted | local-deepseek-v4.1-flash (sort + LIS O(n log n)) | нет | (см. commit) | Run 2/2, Submit Accepted (2224160721) |
| LC355 | design-twitter | Accepted | local-deepseek-v4.1-flash (HashMap + max-heap) | нет | (см. commit) | Run 1/1, Submit Accepted (2224161841) |
| LC356 | ... | SKIPPED | premium | — | — | пропущен |
| LC357 | count-numbers-with-unique-digits | Accepted | local-deepseek-v4.1-flash (комбинаторика O(1)) | нет | (см. commit) | Run 2/2, Submit Accepted (2224163009) |
| LC358 | ... | SKIPPED | premium | — | — | пропущен |
| LC363 | max-sum-of-rectangle-no-larger-than-k | Accepted | local-deepseek-v4.1-flash (префиксы + TreeSet O(m·n·min·log)) | нет | (см. commit) | Run 2/2, Submit Accepted (2224164916) |
| LC364 | ... | SKIPPED | premium | — | — | пропущен |
| LC365 | water-and-jug-problem | Accepted | local-deepseek-v4.1-flash (Безу + НОД O(log)) | нет | (см. commit) | Run 1/1, Submit Accepted (2224165984) |
| LC367 | valid-perfect-square | Accepted | local-deepseek-v4.1-flash (бинарный поиск O(log n)) | нет | (см. commit) | Run 2/2, Submit Accepted (2224166962) |
| LC368 | largest-divisible-subset | Accepted | local-deepseek-v4.1-flash (DP + backtracking O(n^2)) | нет | (см. commit) | Run 2/2, Submit Accepted (2224167984) |
| LC371 | sum-of-two-integers | Accepted | local-deepseek-v4.1-flash (XOR + carry O(32)) | нет | (см. commit) | Run 2/2, Submit Accepted (2224168953) |
| LC372 | super-pow | Accepted | local-deepseek-v4.1-flash (модулярная экспонента O(len b)) | нет | (см. commit) | Run 3/3, Submit Accepted (2224170030) |
| LC373 | find-k-pairs-with-smallest-sums | Accepted | local-deepseek-v4.1-flash (k-way merge O(k log k)) | нет | (см. commit) | Run 2/2, Submit Accepted (2224171650) |
| LC374 | guess-number-higher-or-lower | Accepted | local-deepseek-v4.1-flash (бинарный поиск O(log n)) | нет | (см. commit) | Run 3/3, Submit Accepted (2224172870) |
| LC375 | guess-number-higher-or-lower-ii | Accepted | local-deepseek-v4.1-flash (интервальная DP + мемоизация) | нет | (см. commit) | Run 3/3, Submit Accepted (2224174328) |
| LC376 | wiggle-subsequence | Accepted | local-deepseek-v4.1-flash (жадные up/down O(n)/O(1)) | нет | (см. commit) | Run 3/3, Submit Accepted (2224175640) |
| LC377 | combination-sum-iv | Accepted | local-deepseek-v4.1-flash (упорядоченные композиции O(target·len)) | нет | (см. commit) | Run 2/2, Submit Accepted (2224176762) |
| LC378 | kth-smallest-element-in-a-sorted-matrix | Accepted | arbiter-fix (оба кандидата: неверная лестница из ТЗ; исправлено на top-right) | нет | (см. commit) | 3×WA → фикс → Accepted (2224179498) |
| LC380 | insert-delete-getrandom-o1 | Accepted | local-deepseek-v4.1-flash (ArrayList+HashMap swap-remove O(1)) | нет | (см. commit) | Run 1/1, Submit Accepted (2224180983) |
| LC379 | ... | SKIPPED | premium | — | — | пропущен |
| LC381 | insert-delete-getrandom-o1-duplicates-allowed | Accepted | arbiter-fix (спека insert: всегда добавляет, true только если не было) | нет | (см. commit) | 3×WA → фикс спеки → Accepted (2224184476) |
| LC382 | linked-list-random-node | Accepted | local-deepseek-v4.1-flash (reservoir sampling O(n)/O(1)) | нет | (см. commit) | Run 1/1, Submit Accepted (2224185603) |
| LC383 | ransom-note | Accepted | local-deepseek-v4.1-flash (count array O(n+m)/O(1)) | нет | (см. commit) | Run 3/3, Submit Accepted (2224186558) |
| LC384 | shuffle-an-array | Accepted | local-deepseek-v4.1-flash (Fisher-Yates + clone O(n)) | нет | (см. commit) | Run 1/1, Submit Accepted (2224187617) |
| LC385 | mini-parser | Accepted | local-deepseek-v4.1-flash (recursive descent O(n)) | нет | (см. commit) | Run 2/2, Submit Accepted (2224188658) |
| LC386 | lexicographical-numbers | Accepted | local-deepseek-v4.1-flash (итеративный DFS-trie O(n)) | нет | (см. commit) | Run 2/2, Submit Accepted (2224189649) |
| LC387 | first-unique-character-in-a-string | Accepted | local-deepseek-v4.1-flash (два прохода O(n)/O(1)) | нет | (см. commit) | Run 3/3, Submit Accepted (2224190724) |
| LC388 | longest-absolute-file-path | Accepted | local-deepseek-v4.1-flash (level-array префиксы O(n)) | нет | (см. commit) | Run 3/3, Submit Accepted (2224191604) |
| LC389 | find-the-difference | Accepted | local-deepseek-v4.1-flash (XOR-отмена O(n)/O(1)) | нет | (см. commit) | Run 2/2, Submit Accepted (2224192123) |
| LC390 | elimination-game | Accepted | local-deepseek-v4.1-flash (математика head/step O(log n)) | нет | (см. commit) | Run 2/2, Submit Accepted (2224193695) |
| LC391 | perfect-rectangle | Accepted | local-deepseek-v4.1-flash (углы+площадь O(N)) | нет | (см. commit) | Run 3/3, Submit Accepted (2224194530) |
| LC392 | is-subsequence | Accepted | local-deepseek-v4.1-flash (два указателя O(|t|)) | нет | (см. commit) | Run 2/2, Submit Accepted (2224195256) |
| LC393 | utf-8-validation | Accepted | local-deepseek-v4.1-flash (маски UTF-8 O(n)/O(1)) | нет | (см. commit) | Run 2/2, Submit Accepted (2224196088) |
| LC336 | palindrome-pairs | Accepted | local-deepseek-v4.1-flash (граф+BFS, верифицирован brute-force 5000 наборов) | нет | (см. commit) | Submit Accepted (2224352180) |
| LC403 | frog-jump | Accepted | qwen4-multilingual (DP «камень+прыжок», long-защита; верифицировано 3006 кейсов) | нет | (см. commit) | Submit Accepted (2224353898) |
| LC407 | trapping-rain-water-ii | Accepted | local-deepseek-v4.1-flash (min-heap границ, Dijkstra-аналог; 16 кейсов) | нет | (см. commit) | Submit Accepted (2224355541) |
| LC410 | split-array-largest-sum | Accepted | qwen4-multilingual (бинарный поиск по ответу + жадный чек; 19425 кейсов × 2 эталона) | нет | (см. commit) | Submit Accepted (2224356838) |
| LC420 | strong-password-checker | Accepted | local-deepseek-v4.1-flash (кейс-анализ n<6/6..20/>20; BFS 5370 + DP 20008 — 0 расхождений) | нет | (см. commit) | Submit Accepted (2224441620) |
| LC432 | all-oone-data-structure | Accepted | local-deepseek-v4.1-flash (двусвязный список бакетов + HashMap; 20000 рандом-операций против модели) | нет | (см. commit) | Submit Accepted (2224443057) |
| LC440 | k-th-smallest-in-lexicographical-order | Accepted | qwen4-multilingual (дерево префиксов, pre-order пропуск поддеревьев; 5502 проверки) | нет | (см. commit) | Submit Accepted (2224446683) |
| LC446 | arithmetic-slices-ii-subsequence | Accepted | local-deepseek-v4.1-flash (DP diff→count O(n^2); brute-force 1200 массивов) | нет | (см. commit) | Submit Accepted (2224448247) |
| LC458 | poor-pigs | Accepted | local-deepseek-v4.1-flash (states^pigs >= buckets O(log)) | нет | (см. commit) | Submit Accepted (2224449240) |
| LC460 | lfu-cache | Accepted | local-deepseek-v4.1-flash (keyMap + freqMap LinkedHashSet + minFreq O(1)) | нет | (см. commit) | Submit Accepted (2224450312) |
| LC466 | count-the-repetitions | Accepted | local-deepseek-v4.1-flash (цикл по состоянию j в s2; 5000 тестов brute-force) | нет | (см. commit) | Submit Accepted (2224451646) |
| LC472 | concatenated-words | Accepted | local-deepseek-v4.1-flash (Word Break DP + запрет «целиком»; 2000 наборов vs brute) | нет | (см. commit) | Submit Accepted (2224452709) |
| LC479 | largest-palindrome-product | Accepted | local-deepseek-v4.1-flash (half+reverse(half), делитель i от max вниз) | нет | (см. commit) | Submit Accepted (2224453728) |
| LC480 | sliding-window-median | Accepted | local-deepseek-v4.1-flash (2 TreeSet {value,index}; 2500 тестов vs brute; 186 мс на 100k) | нет | (см. commit) | Submit Accepted (2224454828) |
| LC483 | smallest-good-base | Accepted | local-deepseek-v4.1-flash (k от maxK вниз + бинарный поиск b, BigInteger) | нет | (см. commit) | Submit Accepted (2224456158) |
| LC488 | zuma-game | Accepted | local-deepseek-v4.1-flash (DFS+мемо (board,hand), shrink стеком серий) | нет | (см. commit) | Submit Accepted (2224458284) |
| LC493 | reverse-pairs | Accepted | local-deepseek-v4.1-flash (merge sort counting, 2L*a[j]; 3000 тестов vs brute) | нет | (см. commit) | Submit Accepted (2224459539) |
| LC502 | ipo | Accepted | local-deepseek-v4.1-flash (жадность: sort capital + max-heap profits; brute 1200) | нет | (см. commit) | Submit Accepted (2224460626) |
| LC514 | freedom-trail | Accepted | local-deepseek-v4.1-flash (DP по позициям кольца; 2500 тестов vs brute) | нет | (см. commit) | Submit Accepted (2224461840) |
| LC517 | super-washing-machines | Accepted | local-deepseek-v4.1-flash (O(n) prefix balance, max(|pre|,cur); BFS 9330) | нет | (см. commit) | Submit Accepted (2224465066) |
| LC546 | remove-boxes | Accepted | qwen4-multilingual (DP f(l,r,k); brute-force 1200 массивов — 0 расхождений) | нет | (см. commit) | Submit Accepted (2224466715) |
| LC552 | student-attendance-record-ii | Accepted | local-deepseek-v4.1-flash (DP 6 состояний (a,l) O(n)/O(1); brute n=1..10) | нет | (см. commit) | Submit Accepted (2224471170) |
| LC564 | find-the-closest-palindrome | Accepted | local-deepseek-v4.1-flash (кандидаты half±1 + границы разрядности; brute 1..100000) | нет | (см. commit) | Submit Accepted (2224472952) |
| LC587 | erect-the-fence | Accepted | local-deepseek-v4.1-flash (монотонная цепь Эндрю, cross<0 сохраняет коллинеарные; 2200 наборов vs brute) | нет | (см. commit) | Submit Accepted (2224474187) |
| LC591 | tag-validator | Accepted | local-deepseek-v4.1-flash (стек + один проход; 38 тестов) | нет | (см. commit) | Submit Accepted (2224475407) |
| LC600 | non-negative-integers-without-consecutive-ones | Accepted | local-deepseek-v4.1-flash (bit-DP Фибоначчи; brute n=0..10000; 10^9→2178309) | нет | (см. commit) | Submit Accepted (2224476566) |
| LC629 | k-inverse-pairs-array | Accepted | local-deepseek-v4.1-flash (DP скользящее окно O(nk)/O(k); brute n=1..7) | нет | (см. commit) | Submit Accepted (2224477389) |
| LC630 | course-schedule-iii | Accepted | qwen4-multilingual (жадность sort по lastDay + max-heap; brute 2000) | нет | (см. commit) | Submit Accepted (2224478268) |
| LC632 | smallest-range-covering-elements-from-k-lists | Accepted | local-deepseek-v4.1-flash (min-heap k-way merge O(N log k); brute 5000) | нет | (см. commit) | Submit Accepted (2224479286) |
| LC639 | decode-ways-ii | Accepted | local-deepseek-v4.1-flash (O(n) DP с таблицей для '*' и пар; brute 2000+ строк) | нет | (см. commit) | Submit Accepted (2224480311) |
| LC664 | strange-printer | Accepted | local-deepseek-v4.1-flash (интервальный DP O(n^3); BFS brute 13000 строк) | нет | (см. commit) | Submit Accepted (2224481274) |
| LC668 | kth-smallest-number-in-multiplication-table | Accepted | local-deepseek-v4.1-flash (бинарный поиск по значению + countLE; 6084 OK) | нет | (см. commit) | Submit Accepted (2224482263) |
| LC675 | cut-off-trees-for-golf-event | Accepted | local-deepseek-v4.1-flash (sort by height + BFS per tree; 50x50 — 75 мс) | нет | (см. commit) | Submit Accepted (2224483481) |
| LC679 | 24-game | Accepted | local-deepseek-v4.1-flash (backtracking 6 ops, double/eps; 1000 random — 58 мс) | нет | (см. commit) | Submit Accepted (2224484706) |
| LC685 | redundant-connection-ii | Accepted | local-deepseek-v4.1-flash (DSU + 2 случая; 6000 random vs brute) | нет | (см. commit) | Submit Accepted (2224485743) |
| LC689 | maximum-sum-of-3-non-overlapping-subarrays | Accepted | local-deepseek-v4.1-flash (sliding window + left/right best; 5000 random vs brute) | нет | (см. commit) | Submit Accepted (2224486675) |
| LC691 | stickers-to-spell-word | Accepted | qwen4-multilingual (bitmask DP по позициям target; 20000 random vs BFS) | нет | (см. commit) | Submit Accepted (2224487689) |
| LC699 | falling-squares | Accepted | local-deepseek-v4.1-flash (O(n^2) скан пересечений; 5000 random vs симуляция) | нет | (см. commit) | Submit Accepted (2224488633) |
| LC710 | random-pick-with-blacklist | Accepted | local-deepseek-v4.1-flash (remap blacklist<m → free>=m O(1) pick) | нет | (см. commit) | Submit Accepted (2224489480) |
| LC715 | range-module | Accepted | local-deepseek-v4.1-flash (TreeMap непересекающихся интервалов; 5000 random ops vs модель) | нет | (см. commit) | Submit Accepted (2224490566) |
| LC719 | find-k-th-smallest-pair-distance | Accepted | local-deepseek-v4.1-flash (sort + binary search on distance + two pointers; 3000 random vs brute) | нет | (см. commit) | Submit Accepted (2224491552) |
| LC726 | number-of-atoms | Accepted | local-deepseek-v4.1-flash (стек TreeMap-ов; примеры + доп. кейсы) | нет | (см. commit) | Submit Accepted (2224492630) |
| LC730 | count-different-palindromic-subsequences | Accepted | qwen4-multilingual (интервальный DP; exhaustive brute n<=6 + 3000 random) | нет | (см. commit) | Submit Accepted (2224494007) |
| LC732 | my-calendar-iii | Accepted | qwen4-multilingual (TreeMap дельт + префиксный максимум; 30k brute-force ops) | нет | (см. commit) | Submit Accepted (2224495198) |
| LC736 | parse-lisp-expression | Accepted | local-deepseek-v4.1-flash (рекурсивный парсер + стек скоупов; 14 тестов PASS) | нет | (см. commit) | Submit Accepted (2224496817) |
| LC741 | cherry-pickup | Accepted | local-deepseek-v4.1-flash (two-walkers DP по диагонали O(n^3); exhaustive n<=3 + 5000 random) | нет | (см. commit) | Submit Accepted (2224497988) |
| LC745 | prefix-and-suffix-search | Accepted | local-deepseek-v4.1-flash (HashMap "pref#suff" → max index; 6000 random queries vs brute) | нет | (см. commit) | Submit Accepted (2224498977) |
| LC749 | contain-virus | Accepted | local-deepseek-v4.1-flash (жадная симуляция: BFS компонент + threatened-set + walls) | нет | (см. commit) | Submit Accepted (2224620991) |
| LC753 | cracking-the-safe | Accepted | qwen4-multilingual (de Bruijn / Hierholzer) | нет | (см. commit) | Submit Accepted (2224622022) |
| LC757 | set-intersection-size-at-least-two | Accepted | local-deepseek-v4.1-flash (жадность: сортировка по end + две правые точки) | нет | (см. commit) | Submit Accepted (2224623408) |
| LC761 | special-binary-string | Accepted | local-deepseek-v4.1-flash (рекурсия по примитивным блокам + сортировка) | нет | (см. commit) | Submit Accepted (2224625161) |
| LC765 | couples-holding-hands | Accepted | local-deepseek-v4.1-flash (жадность: партнёр a^1 в i+1) | нет | (см. commit) | Submit Accepted (2224626485) |
| LC768 | max-chunks-to-make-sorted-ii | Accepted | local-deepseek-v4.1-flash (монотонный стек максимумов кусков) | нет | (см. commit) | Submit Accepted (2224627852) |
| LC770 | basic-calculator-iv | Accepted | local-deepseek-v4.1-flash (полиномы Map + рекурсивный спуск) | нет | (см. commit) | Submit Accepted (2224629790) |
| LC773 | sliding-puzzle | Accepted | local-deepseek-v4.1-flash (BFS по состояниям 2x3) | нет | (см. commit) | Submit Accepted (2224631096) |
| LC778 | swim-in-rising-water | Accepted | local-deepseek-v4.1-flash (minimax-Дейкстра) | нет | (см. commit) | Submit Accepted (2224632511) |
| LC780 | reaching-points | Accepted | local-deepseek-v4.1-flash (обратный ход + модуль, Евклид) | нет | (см. commit) | Submit Accepted (2224633826) |
| LC782 | transform-to-chessboard | Accepted | local-deepseek-v4.1-flash (XOR-инвариант + типы строк/столбцов) | нет | (см. commit) | Submit Accepted (2224635571) |
| LC793 | preimage-size-of-factorial-zeroes-function | Accepted | local-deepseek-v4.1-flash (бинарный поиск первого x с f(x)>=k) | нет | (см. commit) | Submit Accepted (2224636921) |
| LC798 | smallest-rotation-with-highest-score | Accepted | local-deepseek-v4.1-flash (разностный массив интервалов k) | нет | (см. commit) | Submit Accepted (2224638438) |
| LC801 | minimum-swaps-to-make-sequences-increasing | Accepted | local-deepseek-v4.1-flash (DP keep/swap) | нет | (см. commit) | Submit Accepted (2224640062) |
| LC803 | bricks-falling-when-hit | Accepted | local-deepseek-v4.1-flash (обратный проход + DSU с ROOF) | нет | (см. commit) | Submit Accepted (2224641688) |
| LC805 | split-array-with-same-average | Accepted | local-deepseek-v4.1-flash (meet-in-the-middle) | нет | (см. commit) | Submit Accepted (2224643538) |
| LC810 | chalkboard-xor-game | Accepted | local-deepseek-v4.1-flash (XOR==0 или чётная длина; индукция) | нет | (см. commit) | Submit Accepted (2224645032) |
| LC815 | bus-routes | Accepted | local-deepseek-v4.1-flash (BFS stopToBuses + visitedBus) | нет | (см. commit) | Submit Accepted (2224646960) |
| LC818 | race-car | Accepted | local-deepseek-v4.1-flash (DP по target, R сбрасывает скорость к ±1) | нет | (см. commit) | Submit Accepted (2224650487) |
| LC827 | making-a-large-island | Accepted | local-deepseek-v4.1-flash (BFS-нумерация компонент + уникальные соседи) | нет | (см. commit) | Submit Accepted (2224651965) |
| LC828 | count-unique-characters-of-all-substrings-of-a-given-string | Accepted | local-deepseek-v4.1-flash (вклад (i-prev)*(next-i)) | нет | (см. commit) | Submit Accepted (2224653396) |
| LC829 | consecutive-numbers-sum | Accepted | local-deepseek-v4.1-flash (перебор k + делимость rest) | нет | (см. commit) | Submit Accepted (2224654721) |
| LC834 | sum-of-distances-in-tree | Accepted | local-deepseek-v4.1-flash (rerooting DP) | нет | (см. commit) | Submit Accepted (2224656082) |
| LC839 | similar-string-groups | Accepted | local-deepseek-v4.1-flash (DSU + проверка 2 отличий) | нет | (см. commit) | Submit Accepted (2224657549) |
| LC843 | guess-the-word | Accepted | local-deepseek-v4.1-flash (минимакс pivot + фильтрация) | нет | (см. commit) | Submit Accepted (2224660166) |
| LC847 | shortest-path-visiting-all-nodes | Accepted | local-deepseek-v4.1-flash (BFS по (mask, u)) | нет | (см. commit) | Submit Accepted (2224661957) |
| LC850 | rectangle-area-ii | Accepted | local-deepseek-v4.1-flash (вертикальные полосы + слияние y) | нет | (см. commit) | Submit Accepted (2224663444) |
| LC854 | k-similar-strings | Accepted | local-deepseek-v4.1-flash (BFS + первое несовпадение) | нет | (см. commit) | Submit Accepted (2224665035) |
| LC857 | minimum-cost-to-hire-k-workers | Accepted | local-deepseek-v4.1-flash (сортировка wage/quality + max-heap) | нет | (см. commit) | Submit Accepted (2224666482) |
| LC862 | shortest-subarray-with-sum-at-least-k | Accepted | qwen4-multilingual (префиксы + монотонный deque) | нет | (см. commit) | Submit Accepted (2224668023) |
| LC864 | shortest-path-to-get-all-keys | Accepted | local-deepseek-v4.1-flash (BFS по (r,c,mask)) | нет | (см. commit) | Submit Accepted (2224669848) |
| LC871 | minimum-number-of-refueling-stops | Accepted | local-deepseek-v4.1-flash (DP по числу заправок) | нет | (см. commit) | Submit Accepted (2224671382) |
| LC878 | nth-magical-number | Accepted | qwen4-multilingual (бинарный поиск + inclusion-exclusion) | нет | (см. commit) | Submit Accepted (2224672797) |
| LC879 | profitable-schemes | Accepted | local-deepseek-v4.1-flash (0/1 DP по m и обрезанной прибыли) | нет | (см. commit) | Submit Accepted (2224674342) |
| LC882 | reachable-nodes-in-subdivided-graph | Accepted | qwen4-multilingual (Дейкстра + коридоры вставленных) | нет | (см. commit) | Submit Accepted (2224676170) |
| LC887 | super-egg-drop | Accepted | local-deepseek-v4.1-flash (обратное DP f(e,m)) | нет | (см. commit) | Submit Accepted (2224677586) |
| LC891 | sum-of-subsequence-widths | Accepted | local-deepseek-v4.1-flash (сортировка + вклады 2^i) | нет | (см. commit) | Submit Accepted (2224679191) |
| LC895 | maximum-frequency-stack | Accepted | qwen4-multilingual (freq + groupByFreq + maxFreq) | нет | (см. commit) | Submit Accepted (2224680756) |
| LC899 | orderly-queue | Accepted | local-deepseek-v4.1-flash (k=1 ротации, k>=2 сортировка) | нет | (см. commit) | Submit Accepted (2224682219) |
| LC902 | numbers-at-most-n-given-digit-set | Accepted | local-deepseek-v4.1-flash (комбинаторный поразрядный подсчёт) | нет | (см. commit) | Submit Accepted (2224683782) |
| LC903 | valid-permutations-for-di-sequence | Accepted | local-deepseek-v4.1-flash (DP по рангу последнего + префикс/суффикс суммы) | нет | (см. commit) | Submit Accepted (2224685354) |
| LC906 | super-palindromes | Accepted | qwen4-multilingual (перебор палиндромных корней p<=1e9) | нет | (см. commit) | Submit Accepted (2224686994) |
| LC913 | cat-and-mouse | Accepted | local-deepseek-v4.1-flash (ретроградный BFS по состояниям) | нет | (см. commit) | Submit Accepted (2224689867) |
| LC920 | number-of-music-playlists | Accepted | local-deepseek-v4.1-flash (DP по длине и числу песен) | нет | (см. commit) | Submit Accepted (2224691453) |
| LC924 | minimize-malware-spread | Accepted | local-deepseek-v4.1-flash (BFS компонент + единственный initial) | нет | (см. commit) | Submit Accepted (2224693257) |
| LC927 | three-equal-parts | Accepted | local-deepseek-v4.1-flash (3 хвоста от первых единиц; fix j-1→j) | нет | (см. commit) | Submit Accepted (2224696420), prior WA 2224694996 |
| LC928 | minimize-malware-spread-ii | Accepted | local-deepseek-v4.1-flash (перебор v + BFS без удалённой вершины) | нет | (см. commit) | Submit Accepted (2224698109) |
| LC936 | stamping-the-sequence | Accepted | local-deepseek-v4.1-flash (обратное стирание, очередь + match/mismatch) | нет | (см. commit) | Submit Accepted (2224700021) |
| LC940 | distinct-subsequences-ii | Accepted | qwen4-multilingual (DP: 2*dp - dp[last[c]-1]) | нет | (см. commit) | Submit Accepted (2224701741) |
| LC943 | find-the-shortest-superstring | Accepted | qwen4-multilingual (bitmask TSP по overlap + parent) | нет | (см. commit) | Submit Accepted (2224703859) |
| LC952 | largest-component-size-by-common-factor | Accepted | local-deepseek-v4.1-flash (DSU + простые делители) | нет | (см. commit) | Submit Accepted (2224705491) |
| LC956 | tallest-billboard | Accepted | local-deepseek-v4.1-flash (DP по разнице высот) | нет | (см. commit) | Submit Accepted (2224707226) |
| LC960 | delete-columns-to-make-sorted-iii | Accepted | local-deepseek-v4.1-flash (LIS по столбцам) | нет | (см. commit) | Submit Accepted (2224708787) |
| LC1028 | recover-a-tree-from-preorder-traversal | Accepted | local-deepseek-v4.1-flash (стек пути по глубине) | нет | (см. commit) | Submit Accepted (2224710564) |
| LC1032 | stream-of-characters | Accepted | qwen4-multilingual (trie из перевёрнутых слов) | нет | (см. commit) | Submit Accepted (2224712291) |
| LC1036 | escape-a-large-maze | Accepted | local-deepseek-v4.1-flash (BFS с лимитом 20000 в обе стороны) | нет | (см. commit) | Submit Accepted (2224714314) |
| LC1044 | longest-duplicate-substring | Accepted | local-deepseek-v4.1-flash (суффиксный автомат + occ) | нет | (см. commit) | Submit Accepted (2224716201) |
| LC1074 | number-of-submatrices-that-sum-to-target | Accepted | local-deepseek-v4.1-flash (фиксация строк + 1D префиксы/HashMap) | нет | (см. commit) | Submit Accepted (2224717744) |
| LC1092 | shortest-common-supersequence | Accepted | qwen4-multilingual (LCS DP + восстановление) | нет | (см. commit) | Submit Accepted (2224719300) |
| LC1095 | find-in-mountain-array | Accepted | local-deepseek-v4.1-flash (пик + два бинарных поиска) | нет | (см. commit) | Submit Accepted (2224721014) |
| LC1096 | brace-expansion-ii | Accepted | local-deepseek-v4.1-flash (рекурсивный спуск + Set) | нет | (см. commit) | Submit Accepted (2224722707) |
| LC1106 | parsing-a-boolean-expression | Accepted | local-deepseek-v4.1-flash (стек: ')' + сбор значений) | нет | (см. commit) | Submit Accepted (2224724391) |
| LC1125 | smallest-sufficient-team | Accepted | qwen4-multilingual (битовый DP по маскам навыков) | нет | (см. commit) | Submit Accepted (2224725986) |
| LC1147 | longest-chunked-palindrome-decomposition | Accepted | qwen4-multilingual (жадные два указателя) | нет | (см. commit) | Submit Accepted (2224727681) |
| LC1157 | online-majority-element-in-subarray | Accepted | local-deepseek-v4.1-flash (дерево отрезков Бойера-Мура + позиции) | нет | (см. commit) | Submit Accepted (2224729326) |
| LC1163 | last-substring-in-lexicographical-order | Accepted | local-deepseek-v4.1-flash (two pointers O(n)) | нет | (см. commit) | Submit Accepted (2224730990) |
| LC1172 | dinner-plate-stacks | Accepted | local-deepseek-v4.1-flash (List стеков + TreeSet неполных) | нет | (см. commit) | Submit Accepted (2224732887) |
| LC1178 | number-of-valid-words-for-each-puzzle | Accepted | local-deepseek-v4.1-flash (битовые маски + 64 подмаски) | нет | (см. commit) | Submit Accepted (2224735041) |
| LC1187 | make-array-strictly-increasing | Accepted | qwen4-multilingual (DP Map val→cost + upper_bound) | нет | (см. commit) | Submit Accepted (2224736732) |
| LC1192 | critical-connections-in-a-network | Accepted | local-deepseek-v4.1-flash (итеративный Тарджан, мосты) | нет | (см. commit) | Submit Accepted (2224739102) |
| LC1203 | sort-items-by-groups-respecting-dependencies | Accepted | local-deepseek-v4.1-flash (2-уровневый топосорт Кан) | нет | (см. commit) | Submit Accepted (2224741124) |
| LC1206 | design-skiplist | Accepted | local-deepseek-v4.1-flash (skiplist: случайные уровни + update[]) | нет | (см. commit) | Submit Accepted (2224742860) |
| LC1210 | minimum-moves-to-reach-target-with-rotations | Accepted | local-deepseek-v4.1-flash (BFS по (r,c,dir)) | нет | (см. commit) | Submit Accepted (2224745193) |
| LC1220 | count-vowels-permutation | Accepted | local-deepseek-v4.1-flash (DP 5 состояний) | нет | (см. commit) | Submit Accepted (2224746665) |
| LC1223 | dice-roll-simulation | Accepted | local-deepseek-v4.1-flash (DP по грани и длине серии) | нет | (см. commit) | Submit Accepted (2224748223) |
| LC1224 | maximum-equal-frequency | Accepted | local-deepseek-v4.1-flash (частотные счётчики + 3 условия) | нет | (см. commit) | Submit Accepted (2224749796) |
| LC1235 | maximum-profit-in-job-scheduling | Accepted | local-deepseek-v4.1-flash (WIS DP + upper_bound) | нет | (см. commit) | Submit Accepted (2224751215) |
| LC1240 | tiling-a-rectangle-with-the-fewest-squares | Accepted | local-deepseek-v4.1-flash (skyline DFS + мемоизация) | нет | (см. commit) | Submit Accepted (2224753039) |
| LC1250 | check-if-it-is-a-good-array | Accepted | local-deepseek-v4.1-flash (Безу: gcd == 1) | нет | (см. commit) | Submit Accepted (2224754560) |
| LC1255 | maximum-score-words-formed-by-letters | Accepted | local-deepseek-v4.1-flash (DFS backtracking по словам) | нет | (см. commit) | Submit Accepted (2224756145) |
| LC1263 | minimum-moves-to-move-a-box-to-their-target-location | Accepted | local-deepseek-v4.1-flash (0-1 BFS по (box,player)) | нет | (см. commit) | Submit Accepted (2224757989) |
| LC1269 | number-of-ways-to-stay-in-the-same-place-after-some-steps | Accepted | local-deepseek-v4.1-flash (DP шаг×позиция + обрезка) | нет | (см. commit) | Submit Accepted (2224759277) |
| LC1278 | palindrome-partitioning-iii | Accepted | qwen4-multilingual (cost + DP p×i) | нет | (см. commit) | Submit Accepted (2224760535) |
| LC1284 | minimum-number-of-flips-to-convert-binary-matrix-to-zero-matrix | Accepted | local-deepseek-v4.1-flash (BFS по 2^(mn) состояниям) | нет | (см. commit) | Submit Accepted (2224761890) |
| LC1289 | minimum-falling-path-sum-ii | Accepted | qwen4-multilingual (DP + два минимума) | нет | (см. commit) | Submit Accepted (2224763101) |
| LC1293 | shortest-path-in-a-grid-with-obstacles-elimination | Accepted | local-deepseek-v4.1-flash (BFS (r,c,used)) | нет | (см. commit) | Submit Accepted (2224764342) |
| LC1298 | maximum-candies-you-can-get-from-boxes | Accepted | local-deepseek-v4.1-flash (BFS доступности + hasBox/hasKey/opened) | нет | (см. commit) | Submit Accepted (2224765448) |
| LC1301 | number-of-paths-with-max-score | Accepted | local-deepseek-v4.1-flash (DP по клеткам + счётчики путей) | нет | (см. commit) | Submit Accepted (2224766592) |
| LC1307 | verbal-arithmetic-puzzle | Accepted | local-deepseek-v4.1-flash (столбиковый DFS + carry) | нет | (см. commit) | Submit Accepted (2224767994) |
| LC1312 | minimum-insertion-steps-to-make-a-string-palindrome | Accepted | qwen4-multilingual (интервальное ДП) | нет | (см. commit) | Submit Accepted (2224769074) |
| LC1316 | distinct-echo-substrings | Accepted | local-deepseek-v4.1-flash (двойной rolling hash + Set) | нет | (см. commit) | Submit Accepted (2224770068) |
| LC1320 | minimum-distance-to-type-a-word-using-two-fingers | Accepted | local-deepseek-v4.1-flash (DP по позициям двух пальцев) | нет | (см. commit) | Submit Accepted (2224771134) |
| LC1326 | minimum-number-of-taps-to-open-to-water-a-garden | Accepted | local-deepseek-v4.1-flash (жадное покрытие интервала) | нет | (см. commit) | Submit Accepted (2224772075) |
| LC1330 | reverse-subarray-to-maximize-array-value | Accepted | local-deepseek-v4.1-flash (граничные рёбра + формула 2*(max min - min max)) | нет | (см. commit) | Submit Accepted (2224773210) |
| LC1335 | minimum-difficulty-of-a-job-schedule | Accepted | local-deepseek-v4.1-flash (DP по дням и работам) | нет | (см. commit) | Submit Accepted (2224774079) |
| LC1340 | jump-game-v | Accepted | local-deepseek-v4.1-flash (мемоизированный DFS по DAG) | нет | (см. commit) | Submit Accepted (2224775004) |
| LC1345 | jump-game-iv | Accepted | local-deepseek-v4.1-flash (BFS + группы значений с удалением) | нет | (см. commit) | Submit Accepted (2224775933) |
| LC1349 | maximum-students-taking-exam | Accepted | local-deepseek-v4.1-flash (битмаск-DP по строкам) | нет | (см. commit) | Submit Accepted (2224776851) |
| LC1354 | construct-target-array-with-multiple-sums | Accepted | local-deepseek-v4.1-flash (обратная симуляция + max-heap/modulo) | нет | (см. commit) | Submit Accepted (2224777818) |
| LC1359 | count-all-valid-pickup-and-delivery-options | Accepted | local-deepseek-v4.1-flash (вставка заказа C(2i,2)=i(2i-1)) | нет | (см. commit) | Submit Accepted (2224778687) |
| LC1363 | largest-multiple-of-three | Accepted | local-deepseek-v4.1-flash (жадный подсчёт цифр + удаление минимальных) | нет | (см. commit) | Submit Accepted (2224779640) |
| LC1368 | minimum-cost-to-make-at-least-one-valid-path-in-a-grid | Accepted | qwen4-multilingual (0-1 BFS) | нет | (см. commit) | Submit Accepted (2224780616) |
| LC1373 | maximum-sum-bst-in-binary-tree | Accepted | local-deepseek-v4.1-flash (post-order DFS: isBST/min/max/sum) | нет | (см. commit) | Submit Accepted (2224781575) |
| LC1377 | frog-position-after-t-seconds | Accepted | local-deepseek-v4.1-flash (DFS по дереву с делением вероятности) | нет | (см. commit) | Submit Accepted (2224782493) |
| LC1388 | pizza-with-3n-slices | Accepted | local-deepseek-v4.1-flash (два линейных DP по кругу) | нет | (см. commit) | Submit Accepted (2224783338) |
| LC1392 | longest-happy-prefix | Accepted | local-deepseek-v4.1-flash (KMP prefix function) | нет | (см. commit) | Submit Accepted (2224784159) |
| LC1397 | find-all-good-strings | Accepted | local-deepseek-v4.1-flash (KMP-автомат + digit DP) | нет | (см. commit) | Submit Accepted (2224785012) |
| LC1402 | reducing-dishes | Accepted | local-deepseek-v4.1-flash (сортировка + суффиксная сумма) | нет | (см. commit) | Submit Accepted (2224785820) |
| LC1406 | stone-game-iii | Accepted | local-deepseek-v4.1-flash (zero-sum DP по суффиксам) | нет | (см. commit) | Submit Accepted (2224786529) |
| LC1411 | number-of-ways-to-paint-n-3-grid | Accepted | local-deepseek-v4.1-flash (ДП по типам строк ABA/ABC) | нет | (см. commit) | Submit Accepted (2224787250) |
| LC1416 | restore-the-array | Accepted | local-deepseek-v4.1-flash (DP справа налево) | нет | (см. commit) | Submit Accepted (2224787992) |
| LC1420 | build-array-where-you-can-find-the-maximum-exactly-k-comparisons | Accepted | qwen4-multilingual (DP по длине/максимуму/стоимости) | нет | (см. commit) | Submit Accepted (2224788762) |
| LC1425 | constrained-subsequence-sum | Accepted | local-deepseek-v4.1-flash (DP + монотонная дека) | нет | (см. commit) | Submit Accepted (2224789473) |
| LC1434 | number-of-ways-to-wear-different-hats-to-each-other | Accepted | local-deepseek-v4.1-flash (DP по шляпам + битмаска людей) | нет | (см. commit) | Submit Accepted (2224790178) |
| LC1439 | find-the-kth-smallest-sum-of-a-matrix-with-sorted-rows | Accepted | local-deepseek-v4.1-flash (итеративная обрезка до k сумм) | нет | (см. commit) | Submit Accepted (2224790846) |
| LC1444 | number-of-ways-of-cutting-a-pizza | Accepted | local-deepseek-v4.1-flash (DP по суффиксным прямоугольникам + префиксные суммы) | нет | (см. commit) | Submit Accepted (2224791550) |
| LC1449 | form-largest-integer-with-digits-that-add-up-to-target | Accepted | local-deepseek-v4.1-flash (DP на длину + жадное восстановление) | нет | (см. commit) | Submit Accepted (2224792349) |
| LC1453 | maximum-number-of-darts-inside-of-a-circular-dartboard | Accepted | local-deepseek-v4.1-flash (перебор пар + два центра круга) | нет | (см. commit) | Submit Accepted (2224793160) |
| LC1458 | max-dot-product-of-two-subsequences | Accepted | local-deepseek-v4.1-flash (DP по префиксам) | нет | (см. commit) | Submit Accepted (2224793858) |
| LC1463 | cherry-pickup-ii | Accepted | local-deepseek-v4.1-flash (DP по строкам и столбцам двух роботов) | нет | (см. commit) | Submit Accepted (2224794594) |
| LC1467 | probability-of-a-two-boxes-having-the-same-number-of-distinct-balls | Accepted | local-deepseek-v4.1-flash (DP по цветам + комбинации) | нет | (см. commit) | Submit Accepted (2224795323) |
| LC1473 | paint-house-iii | Accepted | local-deepseek-v4.1-flash (DP по домам: цвет и число кварталов) | нет | (см. commit) | Submit Accepted (2224795974) |
| LC1478 | allocate-mailboxes | Accepted | local-deepseek-v4.1-flash (медианные группы + DP) | нет | (см. commit) | Submit Accepted (2224796595) |
| LC1483 | kth-ancestor-of-a-tree-node | Accepted | local-deepseek-v4.1-flash (binary lifting) | нет | (см. commit) | Submit Accepted (2224797254) |
| LC1489 | find-critical-and-pseudo-critical-edges-in-minimum-spanning-tree | Accepted | local-deepseek-v4.1-flash (Kruskal + DSU, skip/force проверки) | нет | (см. commit) | Submit Accepted (2224797950) |
| LC1494 | parallel-courses-ii | Accepted | local-deepseek-v4.1-flash (bitmask DP, подмаски размера k) | нет | (см. commit) | Submit Accepted (2224798507) |
| LC1499 | max-value-of-equation | Accepted | local-deepseek-v4.1-flash (монотонная дека) | нет | (см. commit) | Submit Accepted (2224799226) |
| LC1505 | minimum-possible-integer-after-at-most-k-adjacent-swaps-on-digits | Accepted | local-deepseek-v4.1-flash (жадность + очереди позиций + Fenwick) | нет | (см. commit) | Submit Accepted (2224799896) |
| LC1510 | stone-game-iv | Accepted | local-deepseek-v4.1-flash (ДП выигрышных/проигрышных позиций) | нет | (см. commit) | Submit Accepted (2224800493) |
| LC1515 | best-position-for-a-service-centre | Accepted | local-deepseek-v4.1-flash (вложенный тернарный поиск) | нет | (см. commit) | Submit Accepted (2224801280) |
| LC1520 | maximum-number-of-non-overlapping-substrings | Accepted | qwen4-multilingual (замкнутые интервалы + жадный выбор) | нет | (см. commit) | Submit Accepted (2224802067) |
| LC1521 | find-a-value-of-a-mysterious-function-closest-to-target | Accepted | local-deepseek-v4.1-flash (различные AND подмассивов на правом конце) | нет | (см. commit) | Submit Accepted (2224802621) |
| LC1526 | minimum-number-of-increments-on-subarrays-to-form-a-target-array | Accepted | local-deepseek-v4.1-flash (сумма положительных подъёмов) | нет | (см. commit) | Submit Accepted (2224803199) |
| LC1531 | string-compression-ii | Accepted | local-deepseek-v4.1-flash (мемоизированный DFS по (i,k,prev,len)) | нет | (см. commit) | Submit Accepted (2224803941) |
| LC1537 | maximum-score-from-performing-multiplication-operations | Accepted | local-deepseek-v4.1-flash (DP по числу взятых слева) | нет | (см. commit) | Submit Accepted (2224804529) |
| LC1542 | find-longest-awesome-substring | Accepted | local-deepseek-v4.1-flash (префиксные маски чётности) | нет | (см. commit) | Submit Accepted (2224805095) |
| LC1547 | minimum-cost-to-cut-a-stick | Accepted | local-deepseek-v4.1-flash (интервальное DP) | нет | (см. commit) | Submit Accepted (2224805607) |
| LC1553 | minimum-number-of-days-to-eat-n-oranges | Accepted | local-deepseek-v4.1-flash (мемоизированная рекурсия f(n)) | нет | (см. commit) | Submit Accepted (2224806147) |
| LC1563 | stone-game-v | Accepted | local-deepseek-v4.1-flash (интервальное ДП с мемоизацией) | нет | (см. commit) | Submit Accepted (2224806763) |
| LC1568 | minimum-number-of-days-to-disconnect-island | Accepted | local-deepseek-v4.1-flash (0/1/2 + BFS-острова) | нет | (см. commit) | Submit Accepted (2224807334) |
| LC1569 | number-of-ways-to-reorder-array-to-get-same-bst | Accepted | local-deepseek-v4.1-flash (рекурсивная комбинаторика C(l+r,l)) | нет | (см. commit) | Submit Accepted (2224807919) |
| LC1575 | count-all-possible-routes | Accepted | local-deepseek-v4.1-flash (мемоизированный DFS (город, топливо)) | нет | (см. commit) | Submit Accepted (2224808429) |
| LC1579 | remove-max-number-of-edges-to-keep-graph-fully-traversable | Accepted | local-deepseek-v4.1-flash (две DSU, type3 первыми) | нет | (см. commit) | Submit Accepted (2224808981) |
| LC1585 | check-if-string-is-transformable-with-substring-sort-operations | Accepted | local-deepseek-v4.1-flash (очереди позиций + инвариант инверсий) | нет | (см. commit) | Submit Accepted (2224809601) |
| LC1591 | strange-printer-ii | Accepted | local-deepseek-v4.1-flash (bbox + граф зависимостей + Кан) | нет | (см. commit) | Submit Accepted (2224810116) |
| LC1595 | minimum-cost-to-connect-two-groups-of-points | Accepted | local-deepseek-v4.1-flash (маска группы2 + minCol) | нет | (см. commit) | Submit Accepted (2224810665) |
| LC1601 | maximum-number-of-achievable-transfer-requests | Accepted | local-deepseek-v4.1-flash (перебор 2^m подмножеств + баланс) | нет | (см. commit) | Submit Accepted (2224811115) |
| LC1606 | find-servers-that-handled-most-number-of-requests | Accepted | local-deepseek-v4.1-flash (TreeSet свободных + min-heap занятых) | нет | (см. commit) | Submit Accepted (2224811628) |
| LC1610 | maximum-number-of-visible-points | Accepted | local-deepseek-v4.1-flash (полярные углы + два указателя) | нет | (см. commit) | Submit Accepted (2224812160) |
| LC1611 | minimum-one-bit-operations-to-make-integers-zero | Accepted | local-deepseek-v4.1-flash (XOR сдвигов / inverse Gray) | нет | (см. commit) | Submit Accepted (2224812709) |
| LC1617 | count-subtrees-with-max-distance-between-cities | Accepted | local-deepseek-v4.1-flash (перебор 2^n масок + BFS-связность + диаметр) | нет | (см. commit) | Submit Accepted (2224813574) |
| LC1622 | fancy-sequence | Accepted | local-deepseek-v4.1-flash (ленивое аффинное преобразование + zeroBefore для m=0) | нет | (см. commit) | Submit Accepted (2224814124) |
| LC1627 | graph-connectivity-with-threshold | Accepted | local-deepseek-v4.1-flash (DSU по кратным z > threshold) | нет | (см. commit) | Submit Accepted (2224815233) |
| LC1632 | rank-transform-of-a-matrix | Accepted | local-deepseek-v4.1-flash (значения по возрастанию + DSU групп + rowMax/colMax) | нет | (см. commit) | Submit Accepted (2226934177) |
| LC1639 | number-of-ways-to-form-a-target-string-given-a-dictionary | Accepted | local-deepseek-v4.1-flash (cnt по столбцам + DP по префиксу target) | нет | (см. commit) | Submit Accepted (2226935059) |
| LC1643 | kth-smallest-instructions | Accepted | local-deepseek-v4.1-flash (жадный выбор + биномы C(h-1+v,h-1)) | нет | (см. commit) | Submit Accepted (2226935816) |
| LC1649 | create-sorted-array-through-instructions | Accepted | local-deepseek-v4.1-flash (координатная компрессия + Фенвик) | нет | (см. commit) | Submit Accepted (2226936620) |
| LC1655 | distribute-repeating-integers | Accepted | local-deepseek-v4.1-flash (частоты + битмаска заказов / подмаски) | нет | (см. commit) | Submit Accepted (2226937283) |
| LC1659 | maximize-grid-happiness | Accepted | local-deepseek-v4.1-flash (профильная DP, троичные маски строк) | нет | (см. commit) | Submit Accepted (2226938230) |
| LC1665 | minimum-initial-energy-to-finish-tasks | Accepted | local-deepseek-v4.1-flash (сортировка по (minimum-actual) + обменный аргумент) | нет | (см. commit) | Submit Accepted (2226938941) |
| LC1671 | minimum-number-of-removals-to-make-mountain-array | Accepted | local-deepseek-v4.1-flash (LIS/LDS inc/dec + внутренний пик) | нет | (см. commit) | Submit Accepted (2226939631) |
| LC1675 | minimize-deviation-in-array | Accepted | local-deepseek-v4.1-flash (max-heap + жадное деление максимума) | нет | (см. commit) | Submit Accepted (2226940356) |
| LC1681 | minimum-incompatibility | Accepted | local-deepseek-v4.1-flash (битмаск-DP + канонический наименьший непокрытый индекс) | нет | (см. commit) | Submit Accepted (2226941074) |
| LC1687 | delivering-boxes-from-storage-to-ports | Accepted | local-deepseek-v4.1-flash (DP по префиксам + монотонная deque) | нет | (см. commit) | Submit Accepted (2226941796) |
| LC1691 | maximum-height-by-stacking-cuboids | Accepted | qwen4-multilingual (нормализация троек + сортировка + DP) | нет | (см. commit) | Submit Accepted (2226942950) |
| LC1697 | checking-existence-of-edge-length-limited-paths | Accepted | qwen4-multilingual (офлайн DSU: рёбра по весу, запросы по limit) | нет | (см. commit) | Submit Accepted (2226943560) |
