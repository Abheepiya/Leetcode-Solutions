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
        /* stack -> 
        - find length 
        - push to stack till half len then pop if peek == current value if not false if empty ,true
        */
    }
}
