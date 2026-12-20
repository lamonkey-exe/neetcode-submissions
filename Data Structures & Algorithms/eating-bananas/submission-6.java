class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        // Find max of piles
        int max = 0;
        for (int i = 0; i < piles.length; i++) {
            if (piles[i] > max) {
                max = piles[i];
            }
        }

        int low = 0;
        int high = max;
        int k = high;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            long t = 0;
            for (int p : piles) {
                t += Math.ceil((double) p / mid);
            }
            
            if (t <= h) {
                k = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        
        return k;
    }
}
