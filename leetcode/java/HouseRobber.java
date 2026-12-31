/**
 * LeetCode 198. House Robber (Medium)
 *
 * Approach (dynamic programming, two rolling states): walking the street,
 * keep the best haul up to the previous house (prev) and up to the one
 * before it (prev2). At each house choose the better of skipping it
 * (prev) or robbing it (prev2 + nums[i]); robbing two adjacent houses is
 * never allowed, so the rob branch must come from two houses back.
 * Only the last two states are needed, so no dp array is kept.
 * Time O(n), space O(1).
 */
public class HouseRobber {

    public int rob(int[] nums) {
        int prev2 = 0; // Best haul up to two houses ago.
        int prev = 0; // Best haul up to the previous house.
        for (int amount : nums) {
            int current = Math.max(prev, prev2 + amount);
            prev2 = prev;
            prev = current;
        }
        return prev;
    }

    public static void main(String[] args) {
        HouseRobber sol = new HouseRobber();
        assert sol.rob(new int[]{1, 2, 3, 1}) == 4;
        assert sol.rob(new int[]{2, 7, 9, 3, 1}) == 12;
        assert sol.rob(new int[]{2, 1, 1, 2}) == 4;
        assert sol.rob(new int[]{5}) == 5;
        assert sol.rob(new int[]{1, 2}) == 2;
        assert sol.rob(new int[]{0}) == 0;
        System.out.println("House Robber: OK");
    }
}
