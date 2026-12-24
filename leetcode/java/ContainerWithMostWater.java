/**
 * LeetCode 11. Container With Most Water (Medium)
 *
 * Approach: two pointers at both ends. The area is limited by the shorter
 * line, so moving the taller line inward can only shrink the width without
 * raising that limit -- it can never improve the area. Always move the
 * shorter line instead, which is the only move that might find a taller
 * wall. That discards one candidate per step, giving a linear scan.
 * Time O(n), space O(1).
 */
class ContainerWithMostWater {
    public int maxArea(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int best = 0;
        while (left < right) {
            int width = right - left;
            int area = width * Math.min(height[left], height[right]);
            best = Math.max(best, area);
            if (height[left] <= height[right]) {
                left++;
            } else {
                right--;
            }
        }
        return best;
    }

    public static void main(String[] args) {
        ContainerWithMostWater sol = new ContainerWithMostWater();
        System.out.println(sol.maxArea(new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7})); // 49
        System.out.println(sol.maxArea(new int[]{1, 1})); // 1
        System.out.println(sol.maxArea(new int[]{1, 2, 1})); // 2
        System.out.println(sol.maxArea(new int[]{4, 3, 2, 1, 4})); // 16
        System.out.println(sol.maxArea(new int[]{1, 2, 4, 3})); // 4
    }
}
