class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        return subsets(new ArrayList<>(), 0, nums);
    }

    private List<List<Integer>> subsets(List<Integer> curr, int index, int[] nums) {
        if (index == nums.length) {
            List<List<Integer>> result = new ArrayList<>();
            result.add(new ArrayList<>(curr));
            return result;
        }

        curr.add(nums[index]);

        List<List<Integer>> incl = subsets(curr, index + 1, nums);
        
        int val = nums[index];

        while (index < nums.length && nums[index] == val) {
            index++;
        }

        curr.removeLast();

        List<List<Integer>> skip = subsets(curr, index, nums);

        incl.addAll(skip);

        return incl;
    }
}
