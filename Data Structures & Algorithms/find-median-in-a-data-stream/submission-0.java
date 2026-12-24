class MedianFinder {
    PriorityQueue<Integer> maxHeap = new PriorityQueue<Integer>((a, b) -> b - a);
    PriorityQueue<Integer> minHeap = new PriorityQueue<Integer>((a, b) -> a - b);
    public MedianFinder() {}

    public void addNum(int num) {
        maxHeap.add(num);
        minHeap.add(maxHeap.poll());
        if (maxHeap.size() < minHeap.size()) {
            maxHeap.add(minHeap.poll());
        }
    }

    public double findMedian() {
        return maxHeap.size() > minHeap.size() ? maxHeap.peek()
                                               : (minHeap.peek() + maxHeap.peek()) * 0.5;
    }
}
