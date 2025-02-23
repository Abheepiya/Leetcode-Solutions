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
    private static ListNode mergeList(ListNode head1, ListNode head2){
        ListNode dummyNode = new ListNode(-1);
        ListNode temp = dummyNode;
        while(head1!=null && head2!=null){
            if(head1.val < head2.val){
                temp.next = head1;
                head1 = head1.next;
            }
            else {
                temp.next = head2;
                head2 = head2.next;
            }
            temp = temp.next;   
        }
        if(head1==null){
            temp.next = head2;
        }
        else
        temp.next = head1;
       return dummyNode.next;
    }
    private static ListNode sortedList (ListNode head){
        if(head == null || head.next == null) return head;
        ListNode slow = head,fast = head.next;
        while(fast!=null && fast.next!=null){
            slow = slow.next;
            if(fast.next!=null)
             fast = fast.next.next;
            else
            break;
        }
        ListNode part1 = sortedList(slow.next);
        slow.next = null;
        ListNode part2 = sortedList(head);
        return mergeList(part2,part1);
    }
    public ListNode sortList(ListNode head) {
        /*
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
        */

       return sortedList(head);
    }
}
