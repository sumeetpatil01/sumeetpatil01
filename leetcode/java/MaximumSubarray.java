/**
 * LeetCode 53. Maximum Subarray (Medium)
 *
 * Approach (Kadane's algorithm): scan once, keeping the best sum of a
 * subarray that ends at the current index. At each value, either extend
 * the previous run by adding it, or start a fresh subarray at this
 * value — whichever is larger. A negative running sum can only drag
 * down anything that follows, so restarting is never worse. The answer
 * is the largest "ending here" sum seen anywhere in the scan.
 * Time O(n), space O(1).
 */
class MaximumSubarray {
    public int maxSubArray(int[] nums) {
        int best = nums[0];
        int endingHere = nums[0];
        for (int i = 1; i < nums.length; i++) {
            endingHere = Math.max(nums[i], endingHere + nums[i]);
            best = Math.max(best, endingHere);
        }
        return best;
    }

    public static void main(String[] args) {
        MaximumSubarray sol = new MaximumSubarray();
        System.out.println(sol.maxSubArray(
                new int[] {-2, 1, -3, 4, -1, 2, 1, -5, 4})); // 6
        System.out.println(sol.maxSubArray(new int[] {1})); // 1
        System.out.println(sol.maxSubArray(
                new int[] {5, 4, -1, 7, 8})); // 23
        System.out.println(sol.maxSubArray(new int[] {-3, -2, -1})); // -1
        System.out.println(sol.maxSubArray(new int[] {2, -1, 2})); // 3
    }
}
