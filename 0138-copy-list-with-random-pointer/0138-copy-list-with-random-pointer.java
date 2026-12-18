/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        if (head == null) {
            return head;
        }

        // Step 1: interleave copies: A -> A' -> B -> B' -> ...
        Node curr = head;
        while (curr != null) {
            Node newNode = new Node(curr.val);
            newNode.next = curr.next;
            curr.next = newNode;
            curr = newNode.next;
        }

        // Step 2: set random pointers on the copies
        curr = head;
        while (curr != null) {
            if (curr.random != null) {
                curr.next.random = curr.random.next;
            }
            curr = curr.next.next;   // moved outside the if
        }

        // Step 3: separate the two lists
        curr = head;
        Node newHead = head.next;
        Node newCurr = newHead;
        while (curr != null) {
            curr.next = curr.next.next;          // restore original list
            if (newCurr.next != null) {
                newCurr.next = newCurr.next.next; // link copies together
            }
            curr = curr.next;
            newCurr = newCurr.next;
        }
        return newHead;
    }
}