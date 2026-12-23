class ArrayQueue {
    private final int[] queue;
    private int front;
    private int rear;
    private int size;

    public ArrayQueue() {
        this.queue = new int[101];
        this.front = 0;
        this.rear = 0;
        this.size = 0;
    }

    public void push(int x) {
        if (size == queue.length) return; 
        queue[rear] = x;
        rear = (rear + 1) % queue.length;
        size++;
    }

    public int pop() {
        if (isEmpty()) return -1;
        int val = queue[front];
        front = (front + 1) % queue.length;
        size--;
        return val;
    }

    public int peek() {
        if (isEmpty()) return -1;
        return queue[front];
    }

    public boolean isEmpty() {
        return size == 0;
    }
}