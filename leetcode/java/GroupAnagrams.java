import java.util.*;

/**
 * LeetCode 49. Group Anagrams (Medium)
 *
 * Approach: group strings in a HashMap keyed by their sorted characters --
 * anagrams share the same sorted form.
 * Time O(n * k log k), space O(n * k).
 */
class GroupAnagrams {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> groups = new HashMap<>();
        for (String s : strs) {
            char[] chars = s.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);
            groups.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
        }
        return new ArrayList<>(groups.values());
    }

    public static void main(String[] args) {
        GroupAnagrams sol = new GroupAnagrams();
        List<List<String>> result =
                sol.groupAnagrams(new String[]{"eat", "tea", "tan", "ate", "nat", "bat"});
        result.forEach(Collections::sort);
        result.sort(Comparator.comparingInt(List::size));
        System.out.println(result); // [[bat], [nat, tan], [ate, eat, tea]]
    }
}
