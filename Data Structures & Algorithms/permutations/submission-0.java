class Solution {
    public List<List<Integer>> permute(int[] nums) {
         List<List<Integer>> result =new ArrayList<>();
        backTrackPermute(nums, new ArrayList<>(), result, new boolean[nums.length]);
        return  result;
    }
    void backTrackPermute(
        int[] nums, List<Integer> current, List<List<Integer>> result, boolean[] used) {
        if (current.size() == nums.length) {
            result.add(new ArrayList<>(current));
            return;
        }
        for (int i = 0; i < used.length; i++) {
            if (!used[i]) {
                used[i] = true;
                current.add(nums[i]);
                backTrackPermute(nums, current, result, used);
                used[i] = false;
                current.removeLast();
            }
        }
    }
}
