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
    public int getDecimalValue(ListNode head) {
        // first find length
        int len = 0;
        ListNode temp = head;
        while(temp!=null){
            temp=temp.next;
            len++;
        }
        int pow = len - 1;

        temp = head;

        int ans = 0;

        while(temp!=null){
            if(temp.val == 1){
                ans += Math.pow(2,pow);
            }
            pow--;
            temp = temp.next;
        }

        return ans;
    }
}
