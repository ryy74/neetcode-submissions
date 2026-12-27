class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        return combinations(new ArrayList<>(), 0, candidates, target);
    }

    private List<List<Integer>> combinations(
        List<Integer> curr, 
        int index, 
        int[] candidates, 
        int target
    ) {
        int sum = curr.stream().mapToInt(Integer::intValue).sum();

        if (index == candidates.length || sum > target) {
            List<List<Integer>> result = new ArrayList<>();

            if (sum == target) {
                result.add(new ArrayList<>(curr));
            }

            return result;
        } else if (sum == target) {
            List<List<Integer>> result = new ArrayList<>();
            result.add(new ArrayList<>(curr));
            return result;
        }

        curr.add(candidates[index]);

        List<List<Integer>> incl = combinations(curr, index + 1, candidates, target);

        int val = candidates[index];

        while (index < candidates.length && candidates[index] == val) {
            index++;
        }

        curr.removeLast();

        List<List<Integer>> excl = combinations(curr, index, candidates, target);

        incl.addAll(excl);

        return incl;
    }
}
