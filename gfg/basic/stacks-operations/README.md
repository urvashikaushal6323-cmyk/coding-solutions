# Stack Operations

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Implement a class  **MyStack**  that supports following operations:

- void push(int x): Insert an element x at the top of the stack.
- void pop(): Remove the element from the top of the stack.
- int peek(): Return the element currently at the top of the stack.
- bool isEmpty(): Return true if the stack is empty, otherwise false.
- int getSize(): Return the number of elements currently in the stack.

There will be a sequence of queries  **arr[][]**. The queries are represented in numeric form:

- 1 x - Call push(x)
- 2 - Call pop()
- 3 - Call peek()
- 4 - Call isEmpty()
- 5 - Call getSize()

The driver code will process the queries, call the corresponding functions, and print the outputs of peek(), isEmpty(), getSize() operations. You only need to implement the above five functions.

 **Examples:** 

```
Input: arr[][] = [[1 10], [1 30], [3], [5], [2], [4]]
Output: [30, 2, false]
Explanation: Queries will process as follows:
push(10) into the stack.
push(30) into the stack.
Return top of the stack, i.e. 30.
Return current size of the stack, i.e. 2.
Remove the element from the top of the stack
Stack is non-empty, i.e. return false.
```

```
Input: arr[][] = [[1 5], [3], [2], [4]]
Output: [5, true]
Explanation: Queries will process as follows: 
push(5) into the stack.
Return top of the stack, i.e. 5.
Remove the element from the top of the stack.
Stack is Empty, i.e. return true.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-10T16:22:49.623Z  

```java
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
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/stacks-operations/1)