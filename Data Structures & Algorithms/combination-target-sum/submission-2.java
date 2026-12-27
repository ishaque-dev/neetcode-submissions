class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();
        combinationSumBackTrack(target, result,new ArrayList<>(),0,nums);
        return result;
    }

     private void combinationSumBackTrack(int target, List<List<Integer>> res, List<Integer> combinations, int start,int[] candidates) {

        if (target == 0) {
            res.add(new ArrayList<>(combinations));
            return;
        } 
        for (int i = start; i < candidates.length; i++) {
            if (target < 0) {
                continue;
            }
            combinations.add(candidates[i]);
            combinationSumBackTrack(target - candidates[i], res, combinations, i, candidates);
            combinations.remove(combinations.size() - 1);
        }

    }
}
