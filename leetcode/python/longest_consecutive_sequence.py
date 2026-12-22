"""LeetCode 128. Longest Consecutive Sequence (Medium)

Approach: put every value in a set for O(1) lookups. Only start counting
from a value whose predecessor is absent, so each run is walked exactly
once from its first element instead of being re-walked from every member.
Time O(n), space O(n).
"""
from typing import List


class Solution:
    def longestConsecutive(self, nums: List[int]) -> int:
        values = set(nums)
        longest = 0

        for value in values:
            if value - 1 in values:
                continue  # not the start of a run
            length = 1
            while value + length in values:
                length += 1
            longest = max(longest, length)

        return longest


if __name__ == "__main__":
    sol = Solution()
    assert sol.longestConsecutive([100, 4, 200, 1, 3, 2]) == 4
    assert sol.longestConsecutive([0, 3, 7, 2, 5, 8, 4, 6, 0, 1]) == 9
    assert sol.longestConsecutive([]) == 0
    assert sol.longestConsecutive([1, 1, 1]) == 1
    assert sol.longestConsecutive([-2, -1, 0, 2]) == 3
    print("Longest Consecutive Sequence: OK")
