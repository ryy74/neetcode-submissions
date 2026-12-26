class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        return combinations(new ArrayList<>(), 0, nums, target);
    }

    private List<List<Integer>> combinations(List<Integer> curr, int index, int[] nums, int target) {
        int sum = curr.stream().mapToInt(Integer::intValue).sum();
        if (sum == target) {
            List<List<Integer>> result = new ArrayList<>();
            result.add(new ArrayList<>(curr));
            return result;
        } else if (index == nums.length || sum > target) {
            return new ArrayList<>();
        } 
        curr.add(nums[index]);
        List<List<Integer>> stay = combinations(curr, index, nums, target);
        curr.removeLast();
        List<List<Integer>> move = combinations(curr, index + 1, nums, target);
        stay.addAll(move);
        return stay;
    }
}
