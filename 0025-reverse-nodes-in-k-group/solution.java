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
    private ListNode prev = null;
    private ListNode thead = null;
    public ListNode reverseKGroup(ListNode head, int k) {
        int count = 0;
        ListNode cur = head;
        while (cur != null && count < k) {
            cur = cur.next;
            count++;
        }
        if(count == k){
            // do for the rest of then connect from the last
            cur = reverseKGroup(cur, k);

            // once others are done do mine
            while(count-- >0){
                ListNode nxt = head.next;
                head.next = cur;
                cur = head;
                head = nxt;
            }
            head = cur;
        }
        return head;
    }
}
/*
  
        int len = 0;
        ListNode temp = head;
        while(temp!=null){
            len++;
            temp = temp.next;
        }
        // len - count / k
        // divisble or not, if it is then break it else dont add at last like that only

        // stop count
        while(len%k!=0){
            len--;
        }
        // if stop count prev->cur done
        // keep a count reverse until len!=count
        int count = 0;
        int bp = 0;
        temp = head;
        boolean first = true;
        while(temp!=null){
            count++;
            if(count == len){
                if(prev!=null){
                    prev.next = temp;
                }
                break;
            }
            if(bp == 0){
                thead = temp;
            } 
                ListNode nxt = temp.next;
                temp.next = prev;
                prev = temp;
                if(bp == k-1){
                    bp = 0;
                    prev = null;
                    if(thead!=null){
                        thead.next = temp;
                    }
                    if (first){
                        head = temp;
                        first = false;
                    }
                }
                temp = nxt;
           bp++;
        }
*/
