# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, x):
#         self.val = x
#         self.next = None

class Solution:
    def detectCycle(self, head: Optional[ListNode]) -> Optional[ListNode]:
        p1, p2 = head, head
        while True:
            if not (p2 and p2.next): return None
            p1 = p1.next
            p2 = p2.next.next
            if p1 == p2:
                break

        p1 = head
        while p1 != p2:
            p1 = p1.next
            p2 = p2.next
        return p1
