class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);
        subsetsTwo(nums, res, new ArrayList<>(), 0);
        return res;
    }

    private void subsetsTwo(
        int[] nums, List<List<Integer>> result, List<Integer> current, int index) {
        result.add(new ArrayList<>(current));
        for (int i = index; i < nums.length; i++) {
            if (i > index && nums[i] == nums[i - 1]) {
                continue;
            }
            current.add(nums[i]);
            subsetsTwo(nums, result, current, i + 1);
            current.removeLast();
        }
    }
}
