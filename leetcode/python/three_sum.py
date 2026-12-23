"""LeetCode 15. 3Sum (Medium)

Approach: sort the array, then fix one value and search for the other two
with two pointers moving in from both ends. Sorting makes duplicate
triplets easy to skip: skip a fixed value equal to the previous one, and
after recording a triplet skip equal neighbours on both pointers.
Time O(n^2), space O(1) extra (output aside, ignoring sort).
"""
from typing import List


class Solution:
    def threeSum(self, nums: List[int]) -> List[List[int]]:
        nums.sort()
        result: List[List[int]] = []

        for i in range(len(nums) - 2):
            if nums[i] > 0:
                break  # smallest remaining values are positive; no zero sum
            if i > 0 and nums[i] == nums[i - 1]:
                continue  # same fixed value would repeat triplets

            left, right = i + 1, len(nums) - 1
            while left < right:
                total = nums[i] + nums[left] + nums[right]
                if total < 0:
                    left += 1
                elif total > 0:
                    right -= 1
                else:
                    result.append([nums[i], nums[left], nums[right]])
                    left += 1
                    right -= 1
                    while left < right and nums[left] == nums[left - 1]:
                        left += 1
                    while left < right and nums[right] == nums[right + 1]:
                        right -= 1

        return result


if __name__ == "__main__":
    sol = Solution()
    assert sol.threeSum([-1, 0, 1, 2, -1, -4]) == [[-1, -1, 2], [-1, 0, 1]]
    assert sol.threeSum([0, 1, 1]) == []
    assert sol.threeSum([0, 0, 0]) == [[0, 0, 0]]
    assert sol.threeSum([-2, 0, 1, 1, 2]) == [[-2, 0, 2], [-2, 1, 1]]
    assert sol.threeSum([]) == []
    print("3Sum: OK")
