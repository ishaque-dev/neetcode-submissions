class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        generateSubSet(nums, new ArrayList<>(), 0, result);
        return result;
    }

    void generateSubSet(
        int[] nums, List<Integer> current, int currentIndex, List<List<Integer>> result) {
        result.add(new ArrayList<>(current));
        for (int i = currentIndex; i < nums.length; i++) {
            current.add(nums[i]);
            generateSubSet(nums, current, i + 1, result);
            current.removeLast();
        }
    }
}
