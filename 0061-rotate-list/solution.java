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
        ArrayList<Integer> list = new ArrayList<>();
        while(temp!=null){
            list.add(temp.val);
            temp = temp.next;
        }
        /*
        for(int place =0;place<k;place++){
            int last = list.get(list.size()-1);
            for(int i=0;i<list.size()-1;i++){
                list.add(i,list.get(i+1));
            }
            list.add(0,last);
        }
        */
         int n = list.size();
        k = k % n; // Step 2: Optimize k (avoid extra rotations)

        // Step 3: Rotate the list using slicing
        ArrayList<Integer> rotated = new ArrayList<>();
        rotated.addAll(list.subList(n - k, n)); // Add last k elements
        rotated.addAll(list.subList(0, n - k)); // Add first (n-k) elements
        temp = head;
        int index = 0;
        while(temp!=null && index<list.size()){
            temp.val = rotated.get(index++);
            temp = temp.next;
        }
        return head;
    }
}
