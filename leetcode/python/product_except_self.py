"""LeetCode 238. Product of Array Except Self (Medium)

Approach: answer[i] = (product before i) * (product after i).
Left-to-right pass stores prefix products in the output; right-to-left
pass folds in the suffix product. No division, so zeroes are fine.
Time O(n), space O(1) extra.
"""
from typing import List


class Solution:
    def productExceptSelf(self, nums: List[int]) -> List[int]:
        n = len(nums)
        answer = [1] * n

        prefix = 1
        for i in range(n):
            answer[i] = prefix
            prefix *= nums[i]

        suffix = 1
        for i in range(n - 1, -1, -1):
            answer[i] *= suffix
            suffix *= nums[i]

        return answer


if __name__ == "__main__":
    sol = Solution()
    assert sol.productExceptSelf([1, 2, 3, 4]) == [24, 12, 8, 6]
    assert sol.productExceptSelf([-1, 1, 0, -3, 3]) == [0, 0, 9, 0, 0]
    print("Product Except Self: OK")
