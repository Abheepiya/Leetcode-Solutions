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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        
        // length
        ListNode temp = head;
        int len = 0, count = 0;
        while(temp!=null){
            len++;
            temp = temp.next;
        }

        if(n == len) return head.next;

        int prev = len - n;
        temp = head;
       
        while(temp!=null){
            count++;
            if(count == prev){
                if(temp.next!=null)
                temp.next = temp.next.next;
                break;
            }
            temp = temp.next;
        }
        return head;
    }
}
