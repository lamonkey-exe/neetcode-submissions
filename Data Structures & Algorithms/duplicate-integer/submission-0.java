class Solution {
    public boolean hasDuplicate(int[] nums) {
        boolean dupe = false;
        int temp;

        for (int i = 0; i < nums.length; i++) {
            temp = nums[i];

            for (int j = 0; j < nums.length; j++) {
                if (j != i) {
                    if (temp == nums[j]) {
                        dupe = true;
                    }
                }
            }
        }

        return dupe;
    }
}