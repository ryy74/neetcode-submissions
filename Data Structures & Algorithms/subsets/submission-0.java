class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        return subset(new ArrayList<>(), nums, 0);
    }

    private List<List<Integer>> subset(List<Integer> curr, int[] nums, int index) {
        if (index == nums.length) {
            List<List<Integer>> result = new ArrayList<>();
            result.add(new ArrayList<>(curr));
            return result;
        }

        curr.add(nums[index]);
        List<List<Integer>> include = subset(curr, nums, index + 1);
        curr.removeLast();
        List<List<Integer>> exclude = subset(curr, nums, index + 1);
        include.addAll(exclude);
        return include;
    }
}
