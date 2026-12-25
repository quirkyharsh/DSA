class QueueStack {

    private final int[] queue;
    private int front = 0;
    private int rear = 0;
    private int size;

    public QueueStack() {
        this.queue = new int[101];
        this.front = 0;
        this.rear = 0;
        this.size = 0;
    }

    public void push(int x) {
        int Currsize = size;
        
        queue[rear] = x;
        rear = (rear + 1)% queue.length;
        size++;

        for(int i = 0; i < Currsize; i++){
            int val = queue[front];
            front = (front + 1)% queue.length;

            queue[rear] = val;
            rear = (rear+1)% queue.length;
        }
    }

    public int pop() {
        if(isEmpty()){
            return -1;
        }
        int val = queue[front];
        front = (front+1)% queue.length;
        size--;
        return val;
    }

    public int top() {
        if(isEmpty()){
            return -1;
        }

        return queue[front];
    }

    public boolean isEmpty() {
        return size == 0;
    }
}
