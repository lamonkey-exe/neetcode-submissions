class Solution {
    public int maxProfit(int[] prices) {
        int l = 0;
        int r = 1;
        int max = 0;

        while (r < prices.length) {
            if (prices[l] > prices[r]) {  // if buy high sell low, move window
                l = r;
                r = r + 1;
            } else {  // if buy low sell high, good! check profit
                if (prices[r] - prices[l] > max) {  // higher profit, record it
                    max = prices[r] - prices[l];
                } else {  // increment r ptr to check different day
                    r++;
                }
            }
        }

        // return max only when positive, 0 otherwise
        return max > 0 ? max : 0;
    }
}
