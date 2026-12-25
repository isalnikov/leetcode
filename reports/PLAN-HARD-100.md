# PLAN: 100 Hard-задач (бесплатных, нерешённых) — с 25.12.2026

## Новые требования пользователя (приоритет над старым планом 301–400)
1. Цель: **100 задач с пометкой HARD** (бесплатные, нерешённые), в порядке возрастания LC-номера.
2. В комментариях к каждому решению — **подробный разбор**:
   - ЧТО делаем (постановка, структура данных);
   - ПОЧЕМУ этот подход (рассуждение, ключевой инсайт, почему наивные способы не работают);
   - КАК рассуждали (пошаговая логика вывода алгоритма);
   - МИНИ-ПРИМЕР трассировки прямо в комментариях (вход → промежуточные шаги → выход).
3. Те же требования к файлам в репозитории (русские комментарии + мини-пример трассировки в javadoc).
4. Рабочий процесс без изменений: 2 решателя (qwen4 + local-deepseek) → арбитр (корректность; ничья → deepseek) → inject → Run → Submit → коммит+пуш.
5. Пропускать premium/locked. Одна браузер-вкладка.

## Источник списка
`GET /api/problems/algorithms/` (авторитетный, аутентифицированный):
фильтр `paid_only==false && status!='ac' && difficulty.level==3`, сортировка по `frontend_question_id`.
Всего доступно: **735** задач; берём первые 100.

## Очередь (первые 100, по возрастанию LC)
| # | LC | Slug | Title |
|---|----|------|-------|
| 1 | 335 | self-crossing | Self Crossing | — уже решён ранее (статус API устарел) → SKIP
| 2 | 336 | palindrome-pairs | Palindrome Pairs |
| 3 | 391 | perfect-rectangle | Perfect Rectangle | — уже решён (2224194530) → SKIP
| 4 | 403 | frog-jump | Frog Jump |
| 5 | 407 | trapping-rain-water-ii | Trapping Rain Water II |
| 6 | 410 | split-array-largest-sum | Split Array Largest Sum |
| 7 | 420 | strong-password-checker | Strong Password Checker |
| 8 | 432 | all-oone-data-structure | All O`one Data Structure |
| 9 | 440 | k-th-smallest-in-lexicographical-order | K-th Smallest in Lexicographical Order |
| 10 | 446 | arithmetic-slices-ii-subsequence | Arithmetic Slices II - Subsequence |
| 11 | 458 | poor-pigs | Poor Pigs |
| 12 | 460 | lfu-cache | LFU Cache |
| 13 | 466 | count-the-repetitions | Count The Repetitions |
| 14 | 472 | concatenated-words | Concatenated Words |
| 15 | 479 | largest-palindrome-product | Largest Palindrome Product |
| 16 | 480 | sliding-window-median | Sliding Window Median |
| 17 | 483 | smallest-good-base | Smallest Good Base |
| 18 | 488 | zuma-game | Zuma Game |
| 19 | 493 | reverse-pairs | Reverse Pairs |
| 20 | 502 | ipo | IPO |
| 21 | 514 | freedom-trail | Freedom Trail |
| 22 | 517 | super-washing-machines | Super Washing Machines |
| 23 | 546 | remove-boxes | Remove Boxes |
| 24 | 552 | student-attendance-record-ii | Student Attendance Record II |
| 25 | 564 | find-the-closest-palindrome | Find the Closest Palindrome |
| 26 | 587 | erect-the-fence | Erect the Fence |
| 27 | 591 | tag-validator | Tag Validator |
| 28 | 600 | non-negative-integers-without-consecutive-ones | Non-negative Integers without Consecutive Ones |
| 29 | 629 | k-inverse-pairs-array | K Inverse Pairs Array |
| 30 | 630 | course-schedule-iii | Course Schedule III |
| 31 | 632 | smallest-range-covering-elements-from-k-lists | Smallest Range Covering Elements from K Lists |
| 32 | 639 | decode-ways-ii | Decode Ways II |
| 33 | 664 | strange-printer | Strange Printer |
| 34 | 668 | kth-smallest-number-in-multiplication-table | Kth Smallest Number in Multiplication Table |
| 35 | 675 | cut-off-trees-for-golf-event | Cut Off Trees for Golf Event |
| 36 | 679 | 24-game | 24 Game |
| 37 | 685 | redundant-connection-ii | Redundant Connection II |
| 38 | 689 | maximum-sum-of-3-non-overlapping-subarrays | Maximum Sum of 3 Non-Overlapping Subarrays |
| 39 | 691 | stickers-to-spell-word | Stickers to Spell Word |
| 40 | 699 | falling-squares | Falling Squares |
| 41 | 710 | random-pick-with-blacklist | Random Pick with Blacklist |
| 42 | 715 | range-module | Range Module |
| 43 | 719 | find-k-th-smallest-pair-distance | Find K-th Smallest Pair Distance |
| 44 | 726 | number-of-atoms | Number of Atoms |
| 45 | 730 | count-different-palindromic-subsequences | Count Different Palindromic Subsequences |
| 46 | 732 | my-calendar-iii | My Calendar III |
| 47 | 736 | parse-lisp-expression | Parse Lisp Expression |
| 48 | 741 | cherry-pickup | Cherry Pickup |
| 49 | 745 | prefix-and-suffix-search | Prefix and Suffix Search |
| 50 | 749 | contain-virus | Contain Virus |
| 51 | 753 | cracking-the-safe | Cracking the Safe |
| 52 | 757 | set-intersection-size-at-least-two | Set Intersection Size At Least Two |
| 53 | 761 | special-binary-string | Special Binary String |
| 54 | 765 | couples-holding-hands | Couples Holding Hands |
| 55 | 768 | max-chunks-to-make-sorted-ii | Max Chunks To Make Sorted II |
| 56 | 770 | basic-calculator-iv | Basic Calculator IV |
| 57 | 773 | sliding-puzzle | Sliding Puzzle |
| 58 | 778 | swim-in-rising-water | Swim in Rising Water |
| 59 | 780 | reaching-points | Reaching Points |
| 60 | 782 | transform-to-chessboard | Transform to Chessboard |
| 61 | 793 | preimage-size-of-factorial-zeroes-function | Preimage Size of Factorial Zeroes Function |
| 62 | 798 | smallest-rotation-with-highest-score | Smallest Rotation with Highest Score |
| 63 | 801 | minimum-swaps-to-make-sequences-increasing | Minimum Swaps To Make Sequences Increasing |
| 64 | 803 | bricks-falling-when-hit | Bricks Falling When Hit |
| 65 | 805 | split-array-with-same-average | Split Array With Same Average |
| 66 | 810 | chalkboard-xor-game | Chalkboard XOR Game |
| 67 | 815 | bus-routes | Bus Routes |
| 68 | 818 | race-car | Race Car |
| 69 | 827 | making-a-large-island | Making A Large Island |
| 70 | 828 | count-unique-characters-of-all-substrings-of-a-given-string | Count Unique Characters of All Substrings of a Given String |
| 71 | 829 | consecutive-numbers-sum | Consecutive Numbers Sum |
| 72 | 834 | sum-of-distances-in-tree | Sum of Distances in Tree |
| 73 | 839 | similar-string-groups | Similar String Groups |
| 74 | 843 | guess-the-word | Guess the Word |
| 75 | 847 | shortest-path-visiting-all-nodes | Shortest Path Visiting All Nodes |
| 76 | 850 | rectangle-area-ii | Rectangle Area II |
| 77 | 854 | k-similar-strings | K-Similar Strings |
| 78 | 857 | minimum-cost-to-hire-k-workers | Minimum Cost to Hire K Workers |
| 79 | 862 | shortest-subarray-with-sum-at-least-k | Shortest Subarray with Sum at Least K |
| 80 | 864 | shortest-path-to-get-all-keys | Shortest Path to Get All Keys |
| 81 | 871 | minimum-number-of-refueling-stops | Minimum Number of Refueling Stops |
| 82 | 878 | nth-magical-number | Nth Magical Number |
| 83 | 879 | profitable-schemes | Profitable Schemes |
| 84 | 882 | reachable-nodes-in-subdivided-graph | Reachable Nodes In Subdivided Graph |
| 85 | 887 | super-egg-drop | Super Egg Drop |
| 86 | 891 | sum-of-subsequence-widths | Sum of Subsequence Widths |
| 87 | 895 | maximum-frequency-stack | Maximum Frequency Stack |
| 88 | 899 | orderly-queue | Orderly Queue |
| 89 | 902 | numbers-at-most-n-given-digit-set | Numbers At Most N Given Digit Set |
| 90 | 903 | valid-permutations-for-di-sequence | Valid Permutations for DI Sequence |
| 91 | 906 | super-palindromes | Super Palindromes |
| 92 | 913 | cat-and-mouse | Cat and Mouse |
| 93 | 920 | number-of-music-playlists | Number of Music Playlists |
| 94 | 924 | minimize-malware-spread | Minimize Malware Spread |
| 95 | 927 | three-equal-parts | Three Equal Parts |
| 96 | 928 | minimize-malware-spread-ii | Minimize Malware Spread II |
| 97 | 936 | stamping-the-sequence | Stamping The Sequence |
| 98 | 940 | distinct-subsequences-ii | Distinct Subsequences II |
| 99 | 943 | find-the-shortest-superstring | Find the Shortest Superstring |
| 100 | 952 | largest-component-size-by-common-factor | Largest Component Size by Common Factor |

## Примечания
- LC 335 и 391 уже решены в прошлой сессии (статус `status!='ac'` в API мог отставать) — помечены SKIP; фактическая очередь сдвигается: начинаем с LC 336, счётчик 100 задач добиваем до LC ~956 (956 tallest-billboard, 960, 964, 968 — по мере надобности).
- Premium-фильтр применён на уровне API (`paid_only==false`).
