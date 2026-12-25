"""LeetCode 3. Longest Substring Without Repeating Characters (Medium)

Approach: sliding window with a map from each character to the last index
where it was seen. Grow the right edge one character at a time; if that
character already occurs inside the current window, jump the left edge to
just past its previous occurrence instead of shrinking one step at a time.
The left edge only ever moves forward, so every character is processed
once. Track the widest window seen along the way.
Time O(n), space O(min(n, alphabet size)).
"""


class Solution:
    def lengthOfLongestSubstring(self, s: str) -> int:
        last_seen = {}
        left = 0
        best = 0
        for right, ch in enumerate(s):
            if ch in last_seen and last_seen[ch] >= left:
                left = last_seen[ch] + 1
            last_seen[ch] = right
            best = max(best, right - left + 1)
        return best


if __name__ == "__main__":
    sol = Solution()
    assert sol.lengthOfLongestSubstring("abcabcbb") == 3
    assert sol.lengthOfLongestSubstring("bbbbb") == 1
    assert sol.lengthOfLongestSubstring("pwwkew") == 3
    assert sol.lengthOfLongestSubstring("") == 0
    assert sol.lengthOfLongestSubstring("a") == 1
    assert sol.lengthOfLongestSubstring("abba") == 2
    assert sol.lengthOfLongestSubstring("dvdf") == 3
    assert sol.lengthOfLongestSubstring("tmmzuxt") == 5
    print("Longest Substring Without Repeating Characters: OK")
