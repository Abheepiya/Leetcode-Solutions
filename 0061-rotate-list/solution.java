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
    public ListNode rotateRight(ListNode head, int k) {
        if(head == null || k==0) return head;
        ListNode temp = head;
        /*
        ArrayList<Integer> list = new ArrayList<>();
        while(temp!=null){
            list.add(temp.val);
            temp = temp.next;
        }
        */
        /*
        for(int place =0;place<k;place++){
            int last = list.get(list.size()-1);
            for(int i=list.size()-1;i>0;i--){
                list.set(i,list.get(i-1));
            }
            list.set(0,last);
        }
        */
        // int n = list.size();
        // k = k % n; // Optimize k (avoid extra rotations)

        // 1,2,3,4,5 => k = 3 rotation so from 4th index start putting it in left, after that to right
        /*
        ArrayList<Integer> rotated = new ArrayList<>();
        rotated.addAll(list.subList(n - k, n)); // Add last k elements
        rotated.addAll(list.subList(0, n - k)); // Add first (n-k) elements
        temp = head;
        int index = 0;
        while(temp!=null && index<list.size()){
            temp.val = list.get(index++);
            temp = temp.next;
        }
        */

        int len = 1;
        while(temp.next!=null){
            len++;
            temp = temp.next;
        }
        k = k%len; // avoid redundant rotations
        if (k==0) return head;
       
        temp.next = head;
        temp = head;
       int stepsToTail = len - k;
       for(int i=1;i<stepsToTail;i++){
        temp =temp.next;
       }
       head = temp.next;
        temp.next = null;
        return head;
    }
}
