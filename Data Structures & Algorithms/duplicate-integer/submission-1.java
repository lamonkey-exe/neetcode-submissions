class Solution {
    public boolean hasDuplicate(int[] nums) {
        
        Set<Integer> dupeSet = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            dupeSet.add(nums[i]);
        }

        return dupeSet.size() != nums.length;
    }
}