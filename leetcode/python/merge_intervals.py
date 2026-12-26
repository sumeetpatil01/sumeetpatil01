"""LeetCode 56. Merge Intervals (Medium)

Approach: sort the intervals by start time, then sweep once keeping the
last merged interval. If the next interval starts at or before the current
merged interval ends, they overlap (touching counts, e.g. [1,4] and [4,5]),
so extend the end to the later of the two ends. Otherwise the next
interval is disjoint and starts a new merged interval. Sorting is what
makes the single pass correct: after it, any interval that could overlap
the current one must come next.
Time O(n log n) for the sort, space O(n) for the output.
"""


class Solution:
    def merge(self, intervals: list[list[int]]) -> list[list[int]]:
        if not intervals:
            return []
        ordered = sorted(intervals, key=lambda interval: interval[0])
        merged = [list(ordered[0])]
        for start, end in ordered[1:]:
            if start <= merged[-1][1]:
                merged[-1][1] = max(merged[-1][1], end)
            else:
                merged.append([start, end])
        return merged


if __name__ == "__main__":
    sol = Solution()
    assert sol.merge([[1, 3], [2, 6], [8, 10], [15, 18]]) == [[1, 6], [8, 10], [15, 18]]
    assert sol.merge([[1, 4], [4, 5]]) == [[1, 5]]
    assert sol.merge([[4, 7], [1, 4]]) == [[1, 7]]
    assert sol.merge([[1, 4], [2, 3]]) == [[1, 4]]
    assert sol.merge([[1, 4], [5, 6]]) == [[1, 4], [5, 6]]
    assert sol.merge([[1, 4]]) == [[1, 4]]
    assert sol.merge([]) == []
    print("Merge Intervals: OK")
