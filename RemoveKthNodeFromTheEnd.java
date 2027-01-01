/*1. Two-pointer approach: Use two pointers, fast and slow, both initially pointing to head.
2. Move fast pointer first: Move fast exactly n steps ahead.
3. Maintain a gap of n nodes: This gap helps identify the node that needs to be removed.
4. Handle n == length: If fast == null after moving n steps, the node to remove is the head. Return head.next.
5. Initialize slow pointer: If fast is not null, initialize slow = head.
6. Move both pointers: Move fast and slow together until fast.next == null.
7. Delete the target node */




class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
         if(head == null){
            return null;
         }
         ListNode fast = head;
         for(int i=0; i<n; i++){
            fast = fast.next;
         }
        // Because when n equals the length of the list, the node to remove is always the head
         if(fast == null){
            return head.next;
         }
        ListNode slow = head;
        while(fast.next != null){
            slow = slow.next;
            fast = fast.next;
        }
       slow.next = slow.next.next;
        return head;
    }
}
