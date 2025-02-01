/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode detectCycle(ListNode head) {
        if(head == null) return head;
        HashMap<ListNode,Integer> store = new HashMap<>();

        ListNode temp = head;
        while(temp!=null){
            if(store.containsKey(temp)) return temp;
            store.put(temp,store.getOrDefault(temp,0)+1);
            temp = temp.next;
        }
        return null;
    }
}
