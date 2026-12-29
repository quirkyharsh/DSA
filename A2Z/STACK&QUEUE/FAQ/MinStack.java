class MinStack {
    int[] stack;
    int[] minStack;
    private int top;

    public MinStack() {
        this.stack = new int[50000];
        this.minStack = new int[50000];
        this.top = -1;
    }

    public void push(int val) {
        top++;
        stack[top] = val;
        if (top == 0) {
            minStack[top] = val;
        } else {
            minStack[top] = Math.min(val, minStack[top - 1]);
        }
    }

    public void pop() {
        top--;
    }

    public int top() {
        return stack[top];
    }

    public int getMin() {
        return minStack[top];
    }
}