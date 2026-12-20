class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int l = 0;
        int r = 0;
        int[] freq = new int[26];
        int[] count = new int[26];

        // create freq arr to match
        for (int i = 0; i < s1.length(); i++) {
            freq[s1.charAt(i) - 'a']++;
        }
        
            System.out.println(Arrays.toString(freq));

        // sliding window through s2 until arrs match or all the way if not
        while (r < s2.length()) {
            count[s2.charAt(r) - 'a']++;
            r++;
            if (r - l > s1.length()) {
                count[s2.charAt(l) - 'a']--;
                l++;
            }

            System.out.println(Arrays.toString(count));
            if (Arrays.equals(freq, count)) {
                return true;
            }
        }

        return false;
    }
}
