class Solution {
    public int largestRectangleArea(int[] heights) {
        int max = -1;
        Stack<Integer> stack = new Stack<>();

        // Once index reaches end, acts as height smaller than all others
        int[] new_heights = new int[heights.length + 1];
        for (int i = 0; i < heights.length; i++) {
            new_heights[i] = heights[i];
        }
        new_heights[heights.length] = -1;
        heights = new_heights;

        for (int i = 0; i < heights.length; i++) {
            int h = heights[i];

            while (!stack.isEmpty() && h < heights[stack.peek()]) {
                int idx = stack.pop();
                int height = heights[idx];
                int width = stack.isEmpty() ? i : i - stack.peek() - 1;
                int area = height * width;

                if (area > max) {
                    max = area;
                }
            }

            stack.push(i);
        }

        return max;
    }
}
