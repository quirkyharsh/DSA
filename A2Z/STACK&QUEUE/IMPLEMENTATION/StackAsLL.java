class Node{
    int data;
    Node next;

    Node(int value){
        data = value;
        next = null;
    }
}

class LinkedListStack {
    private Node top;

    public LinkedListStack() {
        this.top = null;
    }

    public void push(int x) {
       Node newNode = new Node(x);
       newNode.next = top;
       top = newNode;
    }

    public int pop() {
        if(top == null){
            return -1;
        }
        int val = top.data;
        top = top.next;
        return val;
    }

    public int top() {
        if(top == null){
            return -1;
        }
        return top.data;
    }

    public boolean isEmpty() {
        return top == null;
    }
}
