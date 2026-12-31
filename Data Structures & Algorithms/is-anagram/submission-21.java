class Solution {
    public boolean isAnagram(String s, String t) {
        // anagrams -> true

        // ineligible
        if (s.length() != t.length()) {
            return false;
        }

        // use array map with keys c-'a' - c-'z'
        int[] map = new int[26];
        for (char c : s.toCharArray()) {
            map[c - 'a']++;
        }
        for (char c : t.toCharArray()) {
            map[c - 'a']--;
        }
        for (int n : map) {
            if (n != 0) {
                return false;
            }
        }
        return true;
    }
}
