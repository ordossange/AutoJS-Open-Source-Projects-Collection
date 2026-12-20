# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution:
    def mergeKLists(self, lists: List[Optional[ListNode]]) -> Optional[ListNode]:
        # if len(lists) == 0 or (len(lists) == 1 and lists[0] == None):
        #     return {}
        head = ListNode()
        p = head

        q = []
        heapify(q)
        for l in lists:
            while l:
                heapq.heappush(q, l.val)
                l = l.next
        # print(q)

        while q:
        # for i in range(len(q)):
            v = heapq.heappop(q)
            p.next = ListNode(v)
            p = p.next
        return head.next
