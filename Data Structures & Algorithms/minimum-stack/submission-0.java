class MinStack {
    
    private List<Integer> stack;
    private int min;

    public MinStack() {
        this.stack = new LinkedList<>();
        this.min = Integer.MAX_VALUE;
    }
    
    public void push(int val) {
        this.min = Math.min(this.min, val);
        this.stack.add(val);
    }
    
    public void pop() {
        this.stack.removeLast();
        recomputeMin();
    }
    
    public int top() {
        int top = this.stack.getLast();
        // this.pop();
        return top;
    }

    private void recomputeMin() {
        this.min = Integer.MAX_VALUE;
        for(int anInt : this.stack) {
            this.min = Math.min(min, anInt);
        }
        // System.out.println("new min = " + min + " for " + this.stack);
    }
    
    public int getMin() {
        return this.min;
    }
}
