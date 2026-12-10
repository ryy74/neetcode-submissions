class Solution {
    public int evalRPN(String[] tokens) {
        Set<String> operators = Set.of("+", "-", "*", "/");

        Deque<Integer> stack = new ArrayDeque<>();

        for (String t : tokens) {
            if (operators.contains(t)) {
                int num2 = stack.pop();
                int num1 = stack.pop();

                if (t.equals("+")) {
                    stack.push(num1 + num2);
                } else if (t.equals("-")) {
                    stack.push(num1 - num2);
                } else if (t.equals("*")) {
                    stack.push(num1 * num2);
                } else {
                    stack.push(num1 / num2);
                }
            } else {
                stack.push(Integer.parseInt(t));
            }
        }

        return stack.pop();
    }
}
