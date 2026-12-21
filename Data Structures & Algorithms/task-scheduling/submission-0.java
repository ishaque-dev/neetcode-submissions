class Solution {
    public int leastInterval(char[] tasks, int n) {
        
        int[] list = new int[26];
        int time = 0;
        for (int i : tasks) {
            list[i - 'A']++;
        }
        PriorityQueue<Integer> heap = new PriorityQueue<>(
                (a, b) -> b - a);
        for (Integer integer : list) {
            if (integer > 0)
                heap.add(integer);
        }

        while (!heap.isEmpty()) {
            ArrayList<Integer> temp = new ArrayList<>();
            for (int i = 1; i <= n + 1; i++) {
                if (!heap.isEmpty()) {
                    int freq = heap.poll();
                    freq--;
                    temp.add(freq);
                }

            }
            for (Integer integer : temp) {
                if (integer > 0) {
                    heap.add(integer);
                }
            }

            if (heap.isEmpty()) {
                time += temp.size();
            } else {
                time += n + 1;
            }

        }
        return time;

    
    }
}
