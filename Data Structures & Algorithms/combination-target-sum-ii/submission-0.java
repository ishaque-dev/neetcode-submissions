class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(candidates);
        backTrack(candidates, target, res, new ArrayList<>(), 0);
        return res;
    }

    private void backTrack(int[] candidates, int target, List<List<Integer>> result,
        List<Integer> current, int startIndex) {
        if (target == 0) {
            result.add(new ArrayList<>(current));
            return;
        }
        for (int i = startIndex; i < candidates.length; i++) {
            if (target - candidates[i] < 0) {
                return;
            }
            if (i > startIndex && candidates[i] == candidates[i - 1]) {
                continue;
            }
            current.add(candidates[i]);
            backTrack(candidates, target - candidates[i], result, current, i + 1);
            current.removeLast();
        }
    }
}
