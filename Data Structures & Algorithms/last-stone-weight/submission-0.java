class Solution {
    public int lastStoneWeight(int[] stones) {
             PriorityQueue<Integer> heap = new PriorityQueue<>((a, b) -> b - a);
        for (Integer integer : stones) {
            heap.offer(integer);
        }
        while (heap.size() > 1) {
            int xValue = heap.poll();
            int yValue = heap.poll();
            if (xValue != yValue) {
                heap.offer(Math.abs(xValue - yValue));
            }
        }
        return heap.isEmpty() ? 0 : heap.poll();
    }
}
