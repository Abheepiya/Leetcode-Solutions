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
    public ListNode deleteMiddle(ListNode head) {
        ListNode temp = head;
        int length = 0;
        while(temp!=null){
            length++;
            temp = temp.next;
        }
        temp=head;
        int count = 0;
        ListNode prev = null;
        while(temp!=null){
            if(count == length/2){
                if(prev!=null)
                prev.next = temp.next;
                else
                return temp.next;
            }
            count++;
            prev = temp;
            temp = temp.next;
        }
        return head;
    }
}
