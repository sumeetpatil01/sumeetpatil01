import java.util.Arrays;

/**
 * LeetCode 238. Product of Array Except Self (Medium)
 *
 * Approach: answer[i] = (product before i) * (product after i).
 * Left-to-right pass stores prefix products in the output; right-to-left
 * pass folds in the suffix product. No division, so zeroes are fine.
 * Time O(n), space O(1) extra.
 */
class ProductExceptSelf {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] answer = new int[n];

        int prefix = 1;
        for (int i = 0; i < n; i++) {
            answer[i] = prefix;
            prefix *= nums[i];
        }

        int suffix = 1;
        for (int i = n - 1; i >= 0; i--) {
            answer[i] *= suffix;
            suffix *= nums[i];
        }

        return answer;
    }

    public static void main(String[] args) {
        ProductExceptSelf sol = new ProductExceptSelf();
        System.out.println(Arrays.toString(sol.productExceptSelf(new int[]{1, 2, 3, 4}))); // [24, 12, 8, 6]
        System.out.println(Arrays.toString(sol.productExceptSelf(new int[]{-1, 1, 0, -3, 3}))); // [0, 0, 9, 0, 0]
    }
}
