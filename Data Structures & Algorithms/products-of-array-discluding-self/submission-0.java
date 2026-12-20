class Solution {
    public int[] productExceptSelf(int[] nums) {
        int total = 1;
        int[] res = new int[nums.length];

        for (int i = 0; i < nums.length; i++) {
            for (int j = 0; j < nums.length; j++) {
                if (i != j) {
                    total *= nums[j];
                }
            }
            res[i] = total;
            total = 1;
        }

        return res;
    }
}  
