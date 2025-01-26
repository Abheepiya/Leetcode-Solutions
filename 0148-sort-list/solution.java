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
    public ListNode sortList(ListNode head) {
        ListNode temp1 = head;
        ArrayList<Integer> list = new ArrayList<>();
        while(temp1!=null){
            list.add(temp1.val);
            temp1 = temp1.next;
        }
        Collections.sort(list);
        if(list.size()<=1) return head;
        ListNode result = new ListNode(list.get(0));
        ListNode end = result;
        for(int i=1;i<list.size();i++){
            ListNode temp = new ListNode(list.get(i));
            
            if(result == null){
                result = temp;
                end = result;
            }
            end.next = temp;
            end = end.next;
        }
        return result;
    }
}
