class KthLargest {
    Queue<Integer> heap;
    int heapSize;
    public KthLargest(int k, int[] nums) {
        heap = new PriorityQueue<>((a, b) -> a - b);
        heapSize = k;
        for (int i = 0; i < nums.length; i++) {
            heap.add(nums[i]);
            if (heap.size() > k) {
                heap.poll();
            }
        }
    }

    public int add(int val) {
        heap.add(val);
        while (heap.size() > heapSize) {
            heap.poll();
        }

        return heap.peek();
    }
}
