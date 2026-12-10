class myQueue {
    private int[] arr;
    private int front;     // index of the front element
    private int size;      // how many elements are in the queue
    private int capacity;  // maximum size n

    public myQueue(int n) {
        capacity = n;
        arr = new int[n];
        front = 0;
        size = 0;
    }

    public void enqueue(int x) {
        if (size == capacity) return;          // full, ignore
        int rear = (front + size) % capacity;  // next free slot (wraps around)
        arr[rear] = x;
        size++;
    }

    public void dequeue() {
        if (size == 0) return;                 // empty, nothing to remove
        front = (front + 1) % capacity;        // move front forward (wraps around)
        size--;
    }

    public int getFront() {
        if (size == 0) return -1;
        return arr[front];
    }

    public int getRear() {
        if (size == 0) return -1;
        return arr[(front + size - 1) % capacity];   // last filled slot
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == capacity;
    }
}
