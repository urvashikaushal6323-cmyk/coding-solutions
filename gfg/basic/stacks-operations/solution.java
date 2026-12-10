class MyStack {
    private int[] arr;
    private int top;

    public MyStack() {
        arr = new int[100];   // at most 100 queries, so 100 is enough
        top = -1;             // -1 means the stack is empty
    }

    public void push(int x) {
        arr[++top] = x;       // move top up by 1, then store x there
    }

    public void pop() {
        if (top == -1) return;    // nothing to remove
        top--;                    // just move top down by 1
    }

    public int peek() {
        if (top == -1) return -1; // empty stack
        return arr[top];
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public int getSize() {
        return top + 1;           // top is an index, so size = index + 1
    }
}