/*
class Node{
    int data;
    Node next;

    Node(int x){
        data = x;
        next = null;
    }
}
*/

class Solution {
    public Node insertAtEnd(Node head, int x) {
        // 1. Create the new node with value x
        Node newNode = new Node(x);

        // 2. Edge case: If the list is empty, return the new node as head
        if (head == null) {
            return newNode;
        }

        // 3. Traverse to the last node using a temporary pointer
        Node curr = head;
        while (curr.next != null) {
            curr = curr.next;
        }

        // 4. Attach the new node to the end and return the original head
        curr.next = newNode;

        return head;
    }
}
