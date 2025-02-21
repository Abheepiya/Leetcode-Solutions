/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        // put evrything in array list while traversing one then in another check whether equal then return it
        if(headA == headB) return headA;
       int len1=0,len2=0;
       ListNode temp = headA;
       while(temp!=null){
        len1++;
        temp = temp.next;
       }
       temp = headB;
       while(temp!=null){
        len2++;
        temp = temp.next;
       }
        // identify which is greater
        int diff;
        if(len1>len2){
            diff = len1-len2;
            len2=-1;
        }
        else{
            diff = len2-len1;
            len1=-1;
        }
        
        temp = len1!=-1? headA : headB;
        
            while(temp!=null && diff>0){
                diff--;
                temp = temp.next;
            }
       ListNode temp1=temp,temp2 = len1!=-1? headB : headA;
       while(temp1!=null && temp2!=null && temp1!=temp2){
        temp1 = temp1.next;
        temp2=temp2.next;
       }
       return temp1==temp2?temp1:null;
    }
}
