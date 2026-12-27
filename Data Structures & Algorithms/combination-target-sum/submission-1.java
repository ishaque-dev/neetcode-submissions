class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();
        findCombSum(nums, target, result, 0, new ArrayList<>());
        return result;
    }

    private void findCombSum(
        int[] nums, int target, List<List<Integer>> result, int index, List<Integer> current) {
        if (target == 0) {
            result.add(new ArrayList<>(current));
        }
       
        for (int i = index; i < nums.length; i++) {
             if (target < 0) {
            continue;
        }
            current.add(nums[i]);
            findCombSum(nums, target - nums[i], result, i, current);
            current.removeLast();
        }
    }
}
