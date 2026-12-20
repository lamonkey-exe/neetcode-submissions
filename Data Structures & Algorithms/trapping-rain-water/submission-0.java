class Solution {
    public int trap(int[] height) {
        int w = 0;
        int[] pmax = new int[height.length];
        int[] smax = new int[height.length];
        int[] mins = new int[height.length];
        
        // prefix max
        pmax[0] = 0;
        for (int i = 1; i < height.length; i++) {
            pmax[i] = Math.max(height[i - 1], pmax[i - 1]);
        }

        // suffix max
        smax[smax.length - 1] = 0;
        for (int i = height.length - 2; i >= 0; i--) {
            smax[i] = Math.max(height[i + 1], smax[i + 1]);
        }

        // min array
        for (int i = 0; i < height.length; i++) {
            mins[i] = Math.min(pmax[i], smax[i]);
        }

        // final calc loop
        for (int i = 0; i < height.length; i++) {
            int a = mins[i] - height[i];
            if (a > 0) {
                w += a;
            }
        }

        return w;
    }
}
