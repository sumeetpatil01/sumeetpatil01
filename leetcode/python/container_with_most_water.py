"""LeetCode 11. Container With Most Water (Medium)

Approach: two pointers at both ends. The area is limited by the shorter
line, so moving the taller line inward can only shrink the width without
raising that limit -- it can never improve the area. Always move the
shorter line instead, which is the only move that might find a taller
wall. That discards one candidate per step, giving a linear scan.
Time O(n), space O(1).
"""
from typing import List


class Solution:
    def maxArea(self, height: List[int]) -> int:
        left, right = 0, len(height) - 1
        best = 0
        while left < right:
            width = right - left
            best = max(best, width * min(height[left], height[right]))
            if height[left] <= height[right]:
                left += 1
            else:
                right -= 1
        return best


if __name__ == "__main__":
    sol = Solution()
    assert sol.maxArea([1, 8, 6, 2, 5, 4, 8, 3, 7]) == 49
    assert sol.maxArea([1, 1]) == 1
    assert sol.maxArea([1, 2, 1]) == 2
    assert sol.maxArea([4, 3, 2, 1, 4]) == 16
    assert sol.maxArea([1, 2, 4, 3]) == 4
    assert sol.maxArea([]) == 0
    assert sol.maxArea([5]) == 0
    print("Container With Most Water: OK")
