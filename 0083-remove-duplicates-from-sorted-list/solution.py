# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution:
    def deleteDuplicates(self, head: ListNode | None) -> ListNode | None:
        if not head or not head.next:
            return head

        cur = head

        while cur and cur.next:
            if cur.val == cur.next.val:
                # prev node unchanged, cur node skipped
                cur.next = cur.next.next
            else:
                # update the prev node
                cur = cur.next
        
        return head
        
