class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> charSet = new HashSet<>();
        int l = 0;
        int r = 0;
        int maxlen = 0;

        while (r < s.length()) {
            if (!charSet.contains(s.charAt(r))) {
                charSet.add(s.charAt(r));
                r++;
            } else {
                charSet.remove(s.charAt(l));
                l++;
            }

            int strlen = r - l;
            if (strlen > maxlen) {
                maxlen = strlen;
            }
        }

        return maxlen;
    }
}
