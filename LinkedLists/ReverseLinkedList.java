package LinkedLists;

class ListNode {
    int val;
    ListNode next;
    ListNode(int val) { this.val = val; }
}

// LeetCode 206: Reverse Linked List
// Time: O(n) | Space: O(1)
// Key idea: Save next node before reversing curr.next to avoid losing the list.
public class ReverseLinkedList {
    public ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;

        while (curr != null) {
            ListNode next = curr.next; // Save next node
            curr.next = prev;          // Reverse pointer
            prev = curr;               // Move prev forward
            curr = next;               // Move curr forward
        }
        return prev;
    }
}