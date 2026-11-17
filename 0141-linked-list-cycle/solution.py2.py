# Definition for singly-linked list.
# class ListNode(object):
#     def __init__(self, x):
#         self.val = x
#         self.next = None

class Solution(object):
    def hasCycle(self, head):
        """
        :type head: ListNode
        :rtype: bool
        """
        # if not head or not head.next: 
        if not head:
            return False
        slow = head
        # fast = head.next.next
        fast = head
        # while(fast):
        while(fast and fast.next):
            slow = slow.next
            fast = fast.next.next
            if slow is fast:
                return True
            # slow = slow.next
            # if not fast.next: return False
            # fast = fast.next.next
        return False
        
