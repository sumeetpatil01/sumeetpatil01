# LeetCode Practice

Daily interview practice in **Java and Python** — 2–3 problems a day, with the
approach noted for each so the pattern is easy to revise before interviews.

## 22 Dec 2026

| # | Problem | Difficulty | Pattern | Python | Java |
|---|---------|------------|---------|--------|------|
| 49 | [Group Anagrams](https://leetcode.com/problems/group-anagrams/) | Medium | Hash map + sorted key | [solution](python/group_anagrams.py) | [solution](java/GroupAnagrams.java) |
| 347 | [Top K Frequent Elements](https://leetcode.com/problems/top-k-frequent-elements/) | Medium | Counter + frequency buckets | [solution](python/top_k_frequent.py) | [solution](java/TopKFrequent.java) |
| 238 | [Product of Array Except Self](https://leetcode.com/problems/product-of-array-except-self/) | Medium | Prefix / suffix products | [solution](python/product_except_self.py) | [solution](java/ProductExceptSelf.java) |
| 128 | [Longest Consecutive Sequence](https://leetcode.com/problems/longest-consecutive-sequence/) | Medium | Hash set + run starts | [solution](python/longest_consecutive_sequence.py) | [solution](java/LongestConsecutiveSequence.java) |

### Approaches

**49. Group Anagrams** — Two strings are anagrams iff their sorted characters
match. Use the sorted string (Python: tuple of sorted chars; Java: sorted
`char[]` as a `String`) as a hash-map key and append each word to its group.
Time O(n · k log k), space O(n · k) for n words of length k.

**347. Top K Frequent Elements** — Count frequencies, then bucket values by
frequency (bucket index = count, so no sorting is needed). Walk buckets from
the highest frequency down and collect values until we have k.
Time O(n), space O(n).

**238. Product of Array Except Self** — For each index, answer = (product of
everything before it) × (product of everything after it). One left-to-right
pass stores prefix products in the output array; a right-to-left pass folds in
the suffix product. No division, so zeroes need no special casing.
Time O(n), space O(1) extra (output array aside).

**128. Longest Consecutive Sequence** — Put every value in a hash set, then
only count a run from a value whose predecessor is absent. That way each run
is walked once from its first element rather than re-walked from every
member, keeping the total work linear despite the nested-looking loop.
Time O(n), space O(n).

Problems 49, 347 and 238 were submitted and **Accepted** on LeetCode on
22 Dec 2026; 128 was added the same day with local tests in both languages.

## 23 Dec 2026

| # | Problem | Difficulty | Pattern | Python | Java |
|---|---------|------------|---------|--------|------|
| 15 | [3Sum](https://leetcode.com/problems/3sum/) | Medium | Sort + two pointers | [solution](python/three_sum.py) | [solution](java/ThreeSum.java) |

**15. 3Sum** — Sort first, fix one value, then find the other two with
pointers moving in from both ends of the remainder: move the left pointer
up when the sum is too small, the right pointer down when it is too large.
Sorting also makes de-duplication cheap — skip a fixed value equal to its
predecessor, and after recording a triplet skip equal neighbours on both
pointers so each unique triplet is emitted once.
Time O(n²), space O(1) extra (output aside).

## 24 Dec 2026

| # | Problem | Difficulty | Pattern | Python | Java |
|---|---------|------------|---------|--------|------|
| 11 | [Container With Most Water](https://leetcode.com/problems/container-with-most-water/) | Medium | Two pointers, move shorter wall | [solution](python/container_with_most_water.py) | [solution](java/ContainerWithMostWater.java) |

**11. Container With Most Water** — Start with pointers at both ends.
Area is capped by the shorter wall, so moving the taller wall inward only
shrinks the width and can never help; always move the shorter wall, the
only move that might find a taller one. Each step discards one candidate,
so the scan is linear.
Time O(n), space O(1). Verified locally in Python against the LeetCode
examples plus edge cases (empty / single element); Java mirrors the same
logic.

## 25 Dec 2026

| # | Problem | Difficulty | Pattern | Python | Java |
|---|---------|------------|---------|--------|------|
| 3 | [Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/) | Medium | Sliding window + last-seen map | [solution](python/longest_substring_without_repeating.py) | [solution](java/LongestSubstringWithoutRepeating.java) |

**3. Longest Substring Without Repeating Characters** — Keep a sliding
window of distinct characters and a map from each character to the last
index where it appeared. When the next character already occurs inside the
window, jump the left edge to just past that earlier occurrence rather
than shrinking one step at a time; the left edge only moves forward, so
the scan stays linear. The answer is the widest window seen.
Time O(n), space O(min(n, alphabet size)). Verified locally in Python
against the LeetCode examples plus edge cases (`"abba"`, `"dvdf"`, empty);
Java mirrors the same logic.

## 26 Dec 2026

| # | Problem | Difficulty | Pattern | Python | Java |
|---|---------|------------|---------|--------|------|
| 56 | [Merge Intervals](https://leetcode.com/problems/merge-intervals/) | Medium | Sort by start + sweep | [solution](python/merge_intervals.py) | [solution](java/MergeIntervals.java) |

**56. Merge Intervals** — Sort by start time first; after that, any interval
that could overlap the current merged one must come next, so a single sweep
suffices. If the next interval starts at or before the current end (touching
counts, e.g. `[1,4]` and `[4,5]`), extend the end to the later of the two;
otherwise it is disjoint and starts a new merged interval.
Time O(n log n) for the sort, space O(n). Verified locally in Python against
the LeetCode examples plus edge cases (unsorted input, fully nested,
disjoint, single, empty); Java mirrors the same logic.

## 27 Dec 2026

| # | Problem | Difficulty | Pattern | Python | Java |
|---|---------|------------|---------|--------|------|
| 53 | [Maximum Subarray](https://leetcode.com/problems/maximum-subarray/) | Medium | Kadane's algorithm | [solution](python/maximum_subarray.py) | [solution](java/MaximumSubarray.java) |

**53. Maximum Subarray** — Kadane's algorithm: track the best sum of a
subarray ending at the current index. At each value, either extend the
previous run or start fresh here, whichever is larger — a negative running
sum only drags down whatever follows, so restarting is never worse. The
answer is the largest "ending here" sum seen in the scan.
Time O(n), space O(1). Verified locally in Python against the LeetCode
examples plus edge cases (all-negative, single element); Java mirrors the
same logic.

## 28 Dec 2026

| # | Problem | Difficulty | Pattern | Python | Java |
|---|---------|------------|---------|--------|------|
| 200 | [Number of Islands](https://leetcode.com/problems/number-of-islands/) | Medium | DFS flood fill on grid | [solution](python/number_of_islands.py) | [solution](java/NumberOfIslands.java) |

**200. Number of Islands** — Scan every cell; an unvisited land cell
(`'1'`) must start a new island, so count it and flood-fill its whole
connected component, marking visited land as `'0'` so it is never
counted again. Connectivity is 4-directional, not diagonal, so two
land cells touching only at a corner are separate islands. Each cell
is visited at most once.
Time O(rows × cols), space O(rows × cols) worst case for the DFS stack.
Verified locally in Python against the LeetCode examples plus edge
cases (single water / land cell, diagonal land); Java mirrors the
same logic.

## 29 Dec 2026

| # | Problem | Difficulty | Pattern | Python | Java |
|---|---------|------------|---------|--------|------|
| 33 | [Search in Rotated Sorted Array](https://leetcode.com/problems/search-in-rotated-sorted-array/) | Medium | Modified binary search | [solution](python/search_rotated_sorted_array.py) | [solution](java/SearchRotatedSortedArray.java) |

**33. Search in Rotated Sorted Array** — The array was sorted ascending
and then rotated, so at any midpoint at least one half is still fully
sorted. Compare `nums[lo]` with `nums[mid]` to find which half that is,
check whether the target lies inside that sorted half's range, and
discard the other half. Each step halves the search space, just like
ordinary binary search, even though the whole array is not sorted.
Time O(log n), space O(1). Verified locally in Python against the
LeetCode examples plus edge cases (single element, no rotation,
rotation by one, target at either end, empty); Java mirrors the
same logic.

## 30 Dec 2026

| # | Problem | Difficulty | Pattern | Python | Java |
|---|---------|------------|---------|--------|------|
| 322 | [Coin Change](https://leetcode.com/problems/coin-change/) | Medium | Bottom-up DP (unbounded knapsack) | [solution](python/coin_change.py) | [solution](java/CoinChange.java) |

**322. Coin Change** — Let `dp[a]` be the fewest coins that make amount
`a`, with `dp[0] = 0`. For each amount, try every coin as the last one
used: `dp[a] = 1 + min(dp[a - coin])`. Amounts that cannot be formed stay
at a sentinel above any valid answer, so an unreachable target returns
`-1`. Unlike a greedy largest-coin-first pick, this is always optimal —
with coins `[1, 3, 4]` and amount `6`, greedy gives `4+1+1` while the
optimum is `3+3`.
Time O(amount × number of coins), space O(amount). Verified locally in
Python against the LeetCode examples plus edge cases (greedy-fails case,
exact single coin, amount smaller than every coin, amount 100); Java
mirrors the same logic.

## 31 Dec 2026

| # | Problem | Difficulty | Pattern | Python | Java |
|---|---------|------------|---------|--------|------|
| 198 | [House Robber](https://leetcode.com/problems/house-robber/) | Medium | DP with two rolling states | [solution](python/house_robber.py) | [solution](java/HouseRobber.java) |

**198. House Robber** — Walk the street keeping only the best haul up to
the previous house and up to the one before it. At each house, either
skip it (keep the previous best) or rob it (add its amount to the best
from two houses back, since adjacent houses cannot both be robbed), and
take the larger. Keeping just two rolling states replaces the full
`dp` array.
Time O(n), space O(1). Verified locally in Python against the LeetCode
examples plus edge cases (single house, two houses, zero amount); Java
mirrors the same logic.

## 1 Jan 2027

| # | Problem | Difficulty | Pattern | Python | Java |
|---|---------|------------|---------|--------|------|
| 46 | [Permutations](https://leetcode.com/problems/permutations/) | Medium | Backtracking + used-marker | [solution](python/permutations.py) | [solution](java/Permutations.java) |

**46. Permutations** — Build the ordering one element at a time: at each
position try every value not yet used, mark it, recurse, then unmark it
so sibling branches can use it again. A full-length ordering is a
complete permutation, recorded as a copy because the working list keeps
mutating. The unmark step is the whole trick — without it, later
branches would wrongly see values as taken.
Time O(n × n!), space O(n) besides the output. Verified locally in
Python against the LeetCode examples plus edge cases (single element,
empty, 4 elements giving 24 distinct permutations); Java mirrors the
same logic.

## 2 Jan 2027

| # | Problem | Difficulty | Pattern | Python | Java |
|---|---------|------------|---------|--------|------|
| 78 | [Subsets](https://leetcode.com/problems/subsets/) | Medium | Backtracking by start index | [solution](python/subsets.py) | [solution](java/Subsets.java) |

**78. Subsets** — Record the current subset at every visit, starting with
the empty set. From a start index, append any later element and recurse
past it, so elements are only taken in input order and each subset is
built exactly once; popping after the recursive call restores the prefix
for the next sibling choice. Contrast with 46. Permutations, where order
matters and a used-marker replaces the start index.
Time O(n × 2^n), space O(n) besides the output. Verified locally in
Python against the LeetCode examples plus edge cases (empty, single
element, 5 elements giving 32 distinct subsets); Java mirrors the same
logic.
