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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
       // revrse and add
       // 243 + 564 = 708 ( proper would be 807)
       // either i can find sum then reverse
       // 1245 + 5400 -> (6645)
       /*
       ListNode temp = l1;
       int num1 = 0,num2 = 0;
       while(temp!=null){
        num1 =  num1 * 10 + temp.val;
        temp = temp.next;
       }
       temp = l2;
       while(temp!=null){
        num2 = num2 * 10 + temp.val;
        temp = temp.next;
       }

       int sum = num1 + num2;
        // Convert sum to linked list
       if (sum == 0) return new ListNode(0);  // Edge case
       ListNode finalLL = new ListNode(sum%10);
       sum/=10;
       ListNode end = finalLL;
       while(sum!=0){
        int unit = sum%10;
        temp = new ListNode(unit);
        end.next = temp;
        end = end.next;
        sum/=10;
       }
       return finalLL;
       */
       ListNode temp1 = l1, temp2=l2;
       int carry = 0;
       ListNode result = new ListNode(0);
       ListNode end = result;
       while(temp1!=null && temp2!=null){
        int sum = temp1.val + temp2.val + carry;
        // 10 0 keep 1 carry
        carry = sum/10;
        sum = sum%10;
        end.next = new ListNode(sum);
        end = end.next;
        temp1 = temp1.next;
        temp2 = temp2.next;
       }
       while(temp1!=null){
        int sum = temp1.val + carry;
        carry = sum/10;
        sum = sum%10;
        end.next = new ListNode(sum);
        end = end.next;
        temp1 = temp1.next;
       }
       while(temp2!=null){
        int sum = temp2.val + carry;
        carry = sum/10;
        sum = sum%10;
        end.next = new ListNode(sum);
        end = end.next;
        temp2 = temp2.next;
       }
       if(carry>0){
        end.next = new ListNode(carry);
        end = end.next;
       }
       return result.next;
    }
}
