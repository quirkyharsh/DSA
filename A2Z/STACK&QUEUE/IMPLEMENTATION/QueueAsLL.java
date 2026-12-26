class Node {
    int data;
    Node next;

    Node(int value) {
        this.data = value;
        this.next = null;
    }
}

class LinkedListQueue {
    private Node front;
    private Node rear;

    public LinkedListQueue() {
        this.front = null;
        this.rear = null;
    }

    public void push(int x) {
        Node newNode = new Node(x);
        if (isEmpty()) {
            front = newNode;
        } else {
            rear.next = newNode;
        }
        rear = newNode;
    }

    public int pop() {
        if (isEmpty()) {
            return -1;
        }
        int val = front.data;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        return val;
    }

    public int peek() {
        if (isEmpty()) {
            return -1;
        }
        return front.data;
    }

    public boolean isEmpty() {
        return front == null;
    }
}