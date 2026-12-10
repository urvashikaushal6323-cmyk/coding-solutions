# Delete Middle of Linked List

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a singly linked list, delete the middle of the linked list.

Note:

- If there are even nodes, then there would be two middle nodes, we need to delete the second middle element.
- If the input linked list has a single node, then it should return NULL.

 **Examples:** 

```
Input: LinkedList: 1->2->3->4->5
Output: 1->2->4->5
Explanation:

```

```
Input: LinkedList: 2->4->6->7->5->1
Output: 2->4->6->5->1
Explaination:

```

```
Input: LinkedList: 7 
Output: <empty linked list>
Explanation: There was only one node and it was deleted.
```

 **Constraints:** 
1 <= number of nodes <= 105
1 <= node->data <= 109

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-10T16:20:35.310Z  

```java
/*
class Node {
    int data;
    Node next;
    Node(int d)  { data = d;  next = null; }
}
*/

class Solution {
    Node deleteMid(Node head) {
        // Edge case: empty list or single node
        if (head == null || head.next == null) {
            return null;
        }

        Node slow = head;
        Node fast = head;
        Node prev = null; // Keeps track of the node right before 'slow'

        // Move fast by 2 steps and slow by 1 step
        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            prev = slow;
            slow = slow.next;
        }

        // 'slow' is now at the middle node (second middle if even length)
        // Skip 'slow' to delete it
        prev.next = slow.next;

        return head;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/delete-middle-of-linked-list/1)