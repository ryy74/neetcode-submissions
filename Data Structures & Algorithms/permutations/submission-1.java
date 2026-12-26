class Solution {
    public List<List<Integer>> permute(int[] nums) {
        return permutate(new ArrayList<>(), Arrays.stream(nums).boxed().collect(Collectors.toList()));
    }

    private List<List<Integer>> permutate(List<Integer> curr, List<Integer> remaining) {
        List<List<Integer>> result = new ArrayList<>();

        if (remaining.size() == 0) {
            result.add(new ArrayList<>(curr));
            return result;
        }

        for (int i = 0; i < remaining.size(); i++) {
            curr.add(remaining.get(i));
            remaining.remove(i);
            result.addAll(permutate(curr, remaining));
            remaining.add(i, curr.getLast());
            curr.removeLast();
        }
        return result;
    }
}
