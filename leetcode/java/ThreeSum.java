import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * LeetCode 15. 3Sum (Medium)
 *
 * Approach: sort the array, then fix one value and search for the other
 * two with two pointers moving in from both ends. Sorting makes duplicate
 * triplets easy to skip: skip a fixed value equal to the previous one, and
 * after recording a triplet skip equal neighbours on both pointers.
 * Time O(n^2), space O(1) extra (output aside, ignoring sort).
 */
class ThreeSum {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();

        for (int i = 0; i < nums.length - 2; i++) {
            if (nums[i] > 0) {
                break; // smallest remaining values are positive; no zero sum
            }
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue; // same fixed value would repeat triplets
            }

            int left = i + 1;
            int right = nums.length - 1;
            while (left < right) {
                int total = nums[i] + nums[left] + nums[right];
                if (total < 0) {
                    left++;
                } else if (total > 0) {
                    right--;
                } else {
                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    left++;
                    right--;
                    while (left < right && nums[left] == nums[left - 1]) {
                        left++;
                    }
                    while (left < right && nums[right] == nums[right + 1]) {
                        right--;
                    }
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {
        ThreeSum sol = new ThreeSum();
        System.out.println(sol.threeSum(new int[]{-1, 0, 1, 2, -1, -4}));
        // [[-1, -1, 2], [-1, 0, 1]]
        System.out.println(sol.threeSum(new int[]{0, 1, 1})); // []
        System.out.println(sol.threeSum(new int[]{0, 0, 0})); // [[0, 0, 0]]
        System.out.println(sol.threeSum(new int[]{-2, 0, 1, 1, 2}));
        // [[-2, 0, 2], [-2, 1, 1]]
    }
}
