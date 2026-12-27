"""LeetCode 53. Maximum Subarray (Medium)

Approach (Kadane's algorithm): scan once, keeping the best sum of a
subarray that ends at the current index. At each value, either extend
the previous run by adding it, or start a fresh subarray at this value
— whichever is larger. A negative running sum can only drag down
anything that follows, so restarting is never worse. The answer is
the largest "ending here" sum seen anywhere in the scan.
Time O(n), space O(1).
"""


class Solution:
    def maxSubArray(self, nums: list[int]) -> int:
        best = nums[0]
        ending_here = nums[0]
        for value in nums[1:]:
            ending_here = max(value, ending_here + value)
            best = max(best, ending_here)
        return best


if __name__ == "__main__":
    sol = Solution()
    assert sol.maxSubArray([-2, 1, -3, 4, -1, 2, 1, -5, 4]) == 6
    assert sol.maxSubArray([1]) == 1
    assert sol.maxSubArray([5, 4, -1, 7, 8]) == 23
    assert sol.maxSubArray([-3, -2, -1]) == -1
    assert sol.maxSubArray([2, -1, 2]) == 3
    print("Maximum Subarray: OK")
