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
    public ListNode middleNode(ListNode head) {
        // ListNode temp =head;
        // int len=0;
        // while(temp!=null){
        //     len++;
        //     temp = temp.next;
        // }
        // int targetCount = len/2;
        // int count =0;
        //    temp =head;
        //    while(temp!=null){
        //     if(count == targetCount) return temp;
        //     count++;
        //     temp = temp.next;
        //    }
        // return head;
        ListNode slow = head, fast = head;
        while(fast!=null&&fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
}
