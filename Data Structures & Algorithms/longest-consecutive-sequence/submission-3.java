class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> s = new HashSet<>();
        int longest = 0;
        int len = 0;

        // convert arr to set
        for (int i = 0; i < nums.length; i++) {
            s.add(nums[i]);
        }

        for (int i = 0; i < nums.length; i++) {
            // check if num is valid sequence starter
            if (!s.contains(nums[i] - 1)) {
                len = 1;
                while (s.contains(nums[i] + len)) {
                    len++;
                }
                longest = Math.max(longest, len);
            }
        }

        return longest;
    }
}
