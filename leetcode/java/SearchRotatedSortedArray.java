/**
 * LeetCode 33. Search in Rotated Sorted Array (Medium)
 *
 * Approach (modified binary search): the array was sorted ascending and
 * then rotated, so at any midpoint at least one half is still fully
 * sorted. Work out which half that is by comparing nums[lo] with
 * nums[mid], check whether the target lies inside that sorted half's
 * range, and discard the other half. Each step halves the search space,
 * just like ordinary binary search, even though the whole array is not
 * sorted.
 * Time O(log n), space O(1). Values are distinct, per the problem.
 */
public class SearchRotatedSortedArray {

    public int search(int[] nums, int target) {
        int lo = 0;
        int hi = nums.length - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (nums[mid] == target) {
                return mid;
            }
            if (nums[lo] <= nums[mid]) {
                // Left half [lo..mid] is sorted.
                if (nums[lo] <= target && target < nums[mid]) {
                    hi = mid - 1;
                } else {
                    lo = mid + 1;
                }
            } else {
                // Right half [mid..hi] is sorted.
                if (nums[mid] < target && target <= nums[hi]) {
                    lo = mid + 1;
                } else {
                    hi = mid - 1;
                }
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        SearchRotatedSortedArray sol = new SearchRotatedSortedArray();
        assert sol.search(new int[]{4, 5, 6, 7, 0, 1, 2}, 0) == 4;
        assert sol.search(new int[]{4, 5, 6, 7, 0, 1, 2}, 3) == -1;
        assert sol.search(new int[]{1}, 0) == -1;
        assert sol.search(new int[]{1}, 1) == 0;
        // No rotation, rotation by one, and target at either end.
        assert sol.search(new int[]{1, 2, 3, 4, 5}, 2) == 1;
        assert sol.search(new int[]{3, 1}, 1) == 1;
        assert sol.search(new int[]{4, 5, 6, 7, 0, 1, 2}, 4) == 0;
        assert sol.search(new int[]{4, 5, 6, 7, 0, 1, 2}, 2) == 6;
        assert sol.search(new int[]{}, 5) == -1;
        System.out.println("Search in Rotated Sorted Array: OK");
    }
}
