import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 3. Longest Substring Without Repeating Characters (Medium)
 *
 * Approach: sliding window with a map from each character to the last index
 * where it was seen. Grow the right edge one character at a time; if that
 * character already occurs inside the current window, jump the left edge to
 * just past its previous occurrence instead of shrinking one step at a time.
 * The left edge only ever moves forward, so every character is processed
 * once. Track the widest window seen along the way.
 * Time O(n), space O(min(n, alphabet size)).
 */
class LongestSubstringWithoutRepeating {
    public int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> lastSeen = new HashMap<>();
        int left = 0;
        int best = 0;
        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);
            Integer previous = lastSeen.get(ch);
            if (previous != null && previous >= left) {
                left = previous + 1;
            }
            lastSeen.put(ch, right);
            best = Math.max(best, right - left + 1);
        }
        return best;
    }

    public static void main(String[] args) {
        LongestSubstringWithoutRepeating sol = new LongestSubstringWithoutRepeating();
        System.out.println(sol.lengthOfLongestSubstring("abcabcbb")); // 3
        System.out.println(sol.lengthOfLongestSubstring("bbbbb"));    // 1
        System.out.println(sol.lengthOfLongestSubstring("pwwkew"));   // 3
        System.out.println(sol.lengthOfLongestSubstring(""));         // 0
        System.out.println(sol.lengthOfLongestSubstring("abba"));     // 2
        System.out.println(sol.lengthOfLongestSubstring("dvdf"));     // 3
        System.out.println(sol.lengthOfLongestSubstring("tmmzuxt"));  // 5
    }
}
