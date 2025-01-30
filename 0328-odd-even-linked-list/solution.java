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
    //     ArrayList<Integer> ol = new ArrayList<>();
    //     ArrayList<Integer> el = new ArrayList<>();

    //     while(odd!=null && even!=null){
    //         ol.add(odd.val);
    //         el.add(even.val);
    //         if(odd.next!=null)
    //         odd = odd.next.next;
    //         else{
    //             odd = null;
    //             break;
    //         }
    //         if(even.next!=null)
    //         even = even.next.next;
    //         else{
    //             even = null;
    //             break;
    //         }

    //     }
    //     if(odd!=null)             ol.add(odd.val);
    //     if(even!=null)            el.add(even.val);
  
    //     ListNode result = new ListNode(ol.get(0));
    //     ListNode end = result;
    //     for(int i=1;i<ol.size();i++){
    //          ListNode temp = new ListNode(ol.get(i));
    //          end.next = temp;
    //          end = end.next;
    //     }
    //     for(int i=0;i<el.size();i++){
    //          ListNode temp = new ListNode(el.get(i));
    //          end.next = temp;
    //          end = end.next;
    //     }
    // return result;
    ListNode evenHead = even;
        
        // Traverse the list in one loop, updating pointers properly
        while (even != null && even.next != null) {
            odd.next = even.next; // Link odd to next odd
            odd = odd.next;       // Move odd pointer
            
            even.next = odd.next; // Link even to next even
            even = even.next;     // Move even pointer
        }
        
        // Link last odd node to first even node
        odd.next = evenHead;

        return head;
   
    }
}
 // next not null
    // ListNode nextNode = null;
    // if(odd.next!=null)
    // nextNode = odd.next.next; 
    
    // while(nextNode!=null){
    //     odd.next = nextNode;
    //     odd = nextNode;
    //     if(nextNode.next!=null)
    //     nextNode = nextNode.next.next;
    //     else 
    //     break;
    // }
    // // add 2nd list head to the odd end
    // odd.next = even;
    // nextNode = null;
    // if(even.next!=null)
    // nextNode = even.next.next;
    //  while(nextNode!=null){
    //     even.next = nextNode;
    //     even = nextNode;
    //     if(nextNode.next!=null)
    //     nextNode = nextNode.next.next;
    //     else 
    //     break;
    // }
    // return head;
