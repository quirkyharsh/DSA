class StackQueue {
    private final int[] inStack;
    private final int[] outStack;
    private int topIn;
    private int topOut;

    public StackQueue() {
        inStack = new int[100];
        outStack = new int[100];
        topIn = -1;
        topOut = -1;
    }

    public void push(int x) {
        inStack[++topIn] = x;
    }

    public int pop() {
        if(topOut == -1){
            while(topIn != -1){
                outStack[++topOut] = inStack[topIn--];
            }
        }
        return outStack[topOut--];
    }

    public int peek() {
        if(topOut == -1){
            while(topIn != -1){
                outStack[++topOut] = inStack[topIn--];
            }
        }
        return outStack[topOut];
    }

    public boolean isEmpty() {
        return topIn == -1 && topOut == -1;
    }
}
