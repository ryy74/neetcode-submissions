class MinStack {

    private List<int[]> stack;

    public MinStack() {
        stack = new ArrayList<>();
    }
    
    public void push(int val) {
        if (stack.isEmpty()) {
            stack.add(new int[]{val, val});
        } else {
            stack.add(new int[]{val, Math.min(val, getMin())});
        }
    }
    
    public void pop() {
        stack.removeLast();
    }
    
    public int top() {
        return stack.get(stack.size() - 1)[0];
    }
    
    public int getMin() {
        return stack.get(stack.size() - 1)[1];
    }
}
