"""LeetCode 33. Search in Rotated Sorted Array (Medium)

Approach (modified binary search): the array was sorted ascending and
then rotated, so at any midpoint at least one half is still fully sorted.
Work out which half that is by comparing nums[lo] with nums[mid], check
whether the target lies inside that sorted half's range, and discard the
other half. Each step halves the search space, just like ordinary
binary search, even though the whole array is not sorted.
Time O(log n), space O(1). Values are distinct, per the problem.
"""


class Solution:
    def search(self, nums: list[int], target: int) -> int:
        lo, hi = 0, len(nums) - 1
        while lo <= hi:
            mid = (lo + hi) // 2
            if nums[mid] == target:
                return mid
            if nums[lo] <= nums[mid]:
                # Left half [lo..mid] is sorted.
                if nums[lo] <= target < nums[mid]:
                    hi = mid - 1
                else:
                    lo = mid + 1
            else:
                # Right half [mid..hi] is sorted.
                if nums[mid] < target <= nums[hi]:
                    lo = mid + 1
                else:
                    hi = mid - 1
        return -1


if __name__ == "__main__":
    sol = Solution()
    assert sol.search([4, 5, 6, 7, 0, 1, 2], 0) == 4
    assert sol.search([4, 5, 6, 7, 0, 1, 2], 3) == -1
    assert sol.search([1], 0) == -1
    assert sol.search([1], 1) == 0
    # No rotation, rotation by one, and target at either end.
    assert sol.search([1, 2, 3, 4, 5], 2) == 1
    assert sol.search([3, 1], 1) == 1
    assert sol.search([4, 5, 6, 7, 0, 1, 2], 4) == 0
    assert sol.search([4, 5, 6, 7, 0, 1, 2], 2) == 6
    assert sol.search([], 5) == -1
    print("Search in Rotated Sorted Array: OK")
