import java.util.*;

/**
 * LeetCode 347. Top K Frequent Elements (Medium)
 *
 * Approach: count frequencies in a HashMap, bucket values by frequency
 * (bucket index = count), then take values from the highest buckets.
 * Time O(n), space O(n) -- no sorting needed.
 */
class TopKFrequent {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> counts = new HashMap<>();
        for (int n : nums) {
            counts.merge(n, 1, Integer::sum);
        }

        List<Integer>[] buckets = new ArrayList[nums.length + 1];
        for (Map.Entry<Integer, Integer> e : counts.entrySet()) {
            int freq = e.getValue();
            if (buckets[freq] == null) {
                buckets[freq] = new ArrayList<>();
            }
            buckets[freq].add(e.getKey());
        }

        int[] result = new int[k];
        int idx = 0;
        for (int freq = buckets.length - 1; freq > 0 && idx < k; freq--) {
            if (buckets[freq] == null) {
                continue;
            }
            for (int value : buckets[freq]) {
                result[idx++] = value;
                if (idx == k) {
                    break;
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {
        TopKFrequent sol = new TopKFrequent();
        System.out.println(Arrays.toString(sol.topKFrequent(new int[]{1, 1, 1, 2, 2, 3}, 2))); // [1, 2]
        System.out.println(Arrays.toString(sol.topKFrequent(new int[]{1}, 1))); // [1]
    }
}
