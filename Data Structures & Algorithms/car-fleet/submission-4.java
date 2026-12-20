class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        // can be as many car fleets as there are cars
        int[][] sorted = new int[speed.length][2];
        Stack<Double> stack = new Stack<>();

        for (int i = 0; i < speed.length; i++) {
            sorted[i][0] = position[i];
            sorted[i][1] = speed[i];
        }

        // sort pairs by decreasing positions
        Arrays.sort(sorted, (a,b) -> b[0] - a[0]);

        for (int i = 0; i < speed.length; i++) {
            double t = (double) (target - sorted[i][0]) / sorted[i][1];
            if (stack.isEmpty() || t > stack.peek()) {
                // combines with a fleet
                stack.push(t);
            } 
        }

        // System.out.println(Arrays.deepToString(sorted));

        return stack.size();
    }
}
