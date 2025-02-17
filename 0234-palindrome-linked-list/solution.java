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
        if(head==null || head.next==null) return true;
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
        /*
        StringBuilder num = new StringBuilder();
        while(start!=null){
            num.append(start.val);
            start = start.next;
        }
        return num.toString().equals(num.reverse().toString());
        */
        // arraylist,array
        // 10^5 -> 10000
        /*
        int arr[] = new int[100000];
        int index = 0;
        while(start!=null){
            arr[index++] = start.val;
            start = start.next;
        }
       int left = 0,right = index-1;
       while(left<=right && left<index && right>=0){
        if(arr[left] != arr[right]) return false;
        left++;
        right--;
       }
       
       return true;
       */
        /* stack -> 
        - find length 
        - push to stack till half len then pop if peek == current value if not false if empty ,true
        */
        //find mid
        ListNode slow = head,fast=head;
        // reach mid when even -> head.next.next is null, reach mid when odd -> head.next

        while(fast.next!=null && fast.next.next!=null){
            slow = slow.next;
            fast = fast.next.next;
        }
        // from the mid reverse the links
        ListNode prev = null;
        ListNode curr = slow.next;
        while(curr!=null){
            ListNode nxt = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nxt;
        }
      
        //prev is new head now
        ListNode head2 = prev;
        ListNode head1 = head;
        while(head1!=head2 && head1!=null && head2!=null){
            if(head1.val!=head2.val) return false;
            head1 = head1.next;
            head2 = head2.next;
        }
        return true;
    }
}
