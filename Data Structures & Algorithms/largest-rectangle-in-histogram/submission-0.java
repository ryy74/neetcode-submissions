class Solution {
    public int largestRectangleArea(int[] heights) {
        Deque<int[]> stack = new ArrayDeque<>();

        int result = 0;

        for (int i = 0; i < heights.length; i++) {
            int start = i;

            while (!stack.isEmpty() && stack.peek()[0] > heights[i]) {
                int[] popped = stack.pop();
                result = Math.max(result, (i - popped[1]) * popped[0]);
                start = popped[1];
            }

            stack.push(new int[]{heights[i], start});
        }

        while (!stack.isEmpty()) {
            int[] popped = stack.pop();
            result = Math.max(result, (heights.length - popped[1]) * popped[0]);
        }

        return result;
    }
}
