class ArrayStack {

    private final int[] stack;
    private int top;

    public ArrayStack() {
        this.stack = new int[101];
        this.top = -1;
    }

    public void push(int x) {
        stack[++top] = x;
    }

    public int pop() {
        if(isEmpty()){
            return -1;
        }

        return stack[top--];
    }

    public int top() {
        if(isEmpty()){
            return -1;
        }
        return stack[top];
    }

    public boolean isEmpty() {
        return top == -1;
    }
}
