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
    public ListNode deleteDuplicates(ListNode head) {
        if(head == null || head.next == null) return head;

        ListNode prev = head;
        ListNode cur = head.next;

        while(cur!=null){
            if(cur.val != prev.val){
                prev.next = cur;
                prev = cur;
            } else {
                prev.next = null;
            }
            cur = cur.next;
        }
        return head;
    }
}
