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
