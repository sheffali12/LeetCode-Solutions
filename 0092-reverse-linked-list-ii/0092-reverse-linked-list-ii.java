/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode reverseBetween(ListNode head, int left, int right) {
        // ceate a dummy node to point to the head;

        ListNode dummy = new ListNode(0);
        dummy.next = head ;
    // make markers for currentNode

    ListNode leftPre = dummy;
    ListNode currNode = head;

    for(int i = 0 ; i<left-1;i++){
    leftPre = leftPre.next;
    currNode = currNode.next;
    } 
    ListNode sublisted = currNode ;

    ListNode preNode = null;
    for(int i  = 0 ; i<=right-left ; i++){
        ListNode nextNode = currNode.next;
        currNode.next = preNode;
        preNode = currNode ;
        currNode = nextNode;

    } 
    leftPre.next = preNode;
    sublisted.next = currNode;

    return dummy.next;
    }
    
}