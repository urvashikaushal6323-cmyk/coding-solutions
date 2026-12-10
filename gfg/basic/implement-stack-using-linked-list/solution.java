class myStack {

    private class Node {
        int data;
        Node next;
        Node(int data) { this.data = data; }
    }

    private Node top;
    private int count;

    public myStack() {
        top = null;
        count = 0;
    }

    public void push(int x) {
        Node n = new Node(x);
        n.next = top;
        top = n;
        count++;
    }

    public void pop() {
        if (top == null) return;
        top = top.next;
        count--;
    }

    public int peek() {
        if (top == null) return -1;
        return top.data;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public int size() {
        return count;
    }
}