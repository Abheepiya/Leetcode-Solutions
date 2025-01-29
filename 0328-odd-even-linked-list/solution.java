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
    public ListNode oddEvenList(ListNode head) {
        if(head==null || head.next==null) return head;
        ListNode odd = head, even = head.next;
        ArrayList<Integer> ol = new ArrayList<>();
        ArrayList<Integer> el = new ArrayList<>();

        while(odd!=null && even!=null){
            ol.add(odd.val);
            el.add(even.val);
            if(odd.next!=null)
            odd = odd.next.next;
            else{
                odd = null;
                break;
            }
            if(even.next!=null)
            even = even.next.next;
            else{
                even = null;
                break;
            }

        }
        if(odd!=null)             ol.add(odd.val);
        if(even!=null)            el.add(even.val);
  
        ListNode result = new ListNode(ol.get(0));
        ListNode end = result;
        for(int i=1;i<ol.size();i++){
             ListNode temp = new ListNode(ol.get(i));
             end.next = temp;
             end = end.next;
        }
        for(int i=0;i<el.size();i++){
             ListNode temp = new ListNode(el.get(i));
             end.next = temp;
             end = end.next;
        }
    return result;
    }
}
