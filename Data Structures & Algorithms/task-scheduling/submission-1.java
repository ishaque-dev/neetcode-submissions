class Solution {
    public int leastInterval(char[] tasks, int n) {
        Map<Character, Integer> freq = new HashMap<>();
        for (char task : tasks) {
            freq.put(task, freq.getOrDefault(task, 0) + 1);
        }
        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>((a, b) -> b - a);
        priorityQueue.addAll(freq.values());
        int time = 0;
        while (!priorityQueue.isEmpty()) {
            List<Integer> temp = new ArrayList<>();
            for (int i = 0; i < n + 1; i++) {
                if (!priorityQueue.isEmpty()) {
                    temp.add(priorityQueue.poll());
                }
            }
            for (Integer fre : temp) {
                if ((--fre) != 0) {
                priorityQueue.offer(fre);
                }
            }

            time += priorityQueue.isEmpty() ? temp.size() : n + 1;
        }
        return time;
    }
}
