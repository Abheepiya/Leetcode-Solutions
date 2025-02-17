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
    public boolean isPalindrome(ListNode head) {
        ListNode start = head;
        /*
        Integer over flow
        int num = 0;
        while(start!=null){
            num = num * 10 + start.val;
            start = start.next;
        }
        int temp = num;
        int revNum=0;
        while(temp!=0){
            int unit = temp%10;
            revNum = revNum * 10 + unit;
            temp/=10;
        }

        return num==revNum;
        */
        StringBuilder num = new StringBuilder();
        while(start!=null){
            num.append(start.val);
            start = start.next;
        }
        return num.toString().equals(num.reverse().toString());
    }
}
