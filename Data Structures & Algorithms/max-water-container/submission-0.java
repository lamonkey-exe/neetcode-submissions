class Solution {
    public int maxArea(int[] heights) {
        Set<Integer> s = new HashSet<>();
        int l = 0;
        int r = heights.length - 1;
        int max = 0;

        for (int i = 0; i < heights.length; i++) {
            if (r < l) {
                break;
            }

            int w = (r - l) * Math.min(heights[l], heights[r]);
            s.add(w);

            if (heights[l] < heights[r]) {
                l++;
            } else if (heights[l] > heights[r]) {
                r--;
            } else {
                // idk bout edge case where they ==
                l++;
            }
        }

        // find the max water contained
        for (Integer i : s) {
            if (i > max) {
                max = i;
            }
        }

        return max;
    }
}
