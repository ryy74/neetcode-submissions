# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next

class Solution:
    def mergeTwoLists(self, list1: Optional[ListNode], list2: Optional[ListNode]) -> Optional[ListNode]:
        dummy = ListNode()

        tail = dummy

        while list1 or list2:
            if not list1:
                tail.next = list2
                break
            elif not list2:
                tail.next = list1
                break
            
            if list1.val < list2.val:
                temp = list1
                list1 = temp.next
                tail.next = temp
                tail = tail.next
            else:
                temp = list2
                list2 = temp.next
                tail.next = temp
                tail = tail.next

        return dummy.next