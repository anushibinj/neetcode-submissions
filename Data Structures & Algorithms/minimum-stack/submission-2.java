class MinStack {
    
    private Deque<Integer> stack;
    private Deque<Integer> minStack;

    public MinStack() {
        this.stack = new ArrayDeque<>();
        this.minStack = new ArrayDeque<>();
    }
    
    public void push(int val) {
        if(this.minStack.isEmpty() || val <= this.minStack.peek()) {
            this.minStack.push(val);
        }
        this.stack.push(val);
    }
    
    public void pop() {
        if(this.top() == this.getMin()) {
            this.minStack.pop();
        }
        this.stack.pop();
    }
    
    public int top() {
        return this.stack.peek();
    }
    
    public int getMin() {
        return this.minStack.peek();
    }
}
