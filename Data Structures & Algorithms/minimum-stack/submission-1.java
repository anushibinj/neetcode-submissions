class MinStack {
    
    private List<Integer> stack;
    private List<Integer> minStack;

    public MinStack() {
        this.stack = new LinkedList<>();
        this.minStack = new LinkedList<>();
    }
    
    public void push(int val) {
        if(this.minStack.isEmpty() || val <= this.minStack.getLast()) {
            this.minStack.add(val);
        }
        this.stack.add(val);
    }
    
    public void pop() {
        if(this.top() == this.getMin()) {
            this.minStack.removeLast();
        }
        this.stack.removeLast();
    }
    
    public int top() {
        return this.stack.getLast();
    }
    
    public int getMin() {
        return this.minStack.getLast();
    }
}
