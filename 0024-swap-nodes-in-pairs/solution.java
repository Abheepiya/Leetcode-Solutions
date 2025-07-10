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
    public ListNode swapPairs(ListNode head) {
        // don't do anything until you hit the base case -> recursion AFAN
        // swap everything from right to left then return leftmost
        if(head == null || head.next == null) return head;

        ListNode leftNode = head;
        ListNode rightNode = head.next;

        // connect left node to already swapped list
        leftNode.next = swapPairs(head.next.next);
        // all right side is now intact
        rightNode.next = leftNode;

        return rightNode; // new head
    }
}
