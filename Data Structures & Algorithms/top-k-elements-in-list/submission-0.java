class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> frequency = new HashMap<>();

        for (int n : nums) {
            frequency.put(n, frequency.getOrDefault(n, 0) + 1);
        }

        PriorityQueue<Integer> heap = new PriorityQueue<>( (a, b) -> frequency.get(a) - frequency.get(b) );

        for (int n : frequency.keySet()) {
            heap.add(n);
            if (heap.size() > k) {
                heap.poll();
            }
        }

        int[] kElems = new int[k];

        for (int i = 0; i < k; i++) {
            kElems[i] = heap.poll();
        }

        return kElems;
    }
}
