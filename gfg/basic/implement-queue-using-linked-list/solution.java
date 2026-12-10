class myQueue {

    private class Node {
        int data;
        Node next;
        Node(int data) { this.data = data; }
    }

    private Node front;   // first node (dequeue happens here)
    private Node rear;    // last node (enqueue happens here)
    private int count;    // number of elements

    public myQueue() {
        front = null;
        rear = null;
        count = 0;
    }

    public void enqueue(int x) {
        Node n = new Node(x);
        if (rear == null) {        // queue is empty
            front = rear = n;      // the new node is both front and rear
        } else {
            rear.next = n;         // link the old last node to the new node
            rear = n;              // the new node becomes the rear
        }
        count++;
    }

    public void dequeue() {
        if (front == null) return;     // empty, do nothing
        front = front.next;            // move front to the next node
        if (front == null) rear = null; // queue became empty, reset rear too
        count--;
    }

    public int getFront() {
        if (front == null) return -1;
        return front.data;
    }

    public boolean isEmpty() {
        return front == null;
    }

    public int size() {
        return count;
    }
}
