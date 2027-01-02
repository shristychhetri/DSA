/*tc => o(n)  and sc => O(1)
  Approach: Slow & Fast Pointers + Reversal
1. Initialize slow and fast at head.
2. Move slow one step and fast two steps.
3. When fast reaches the end, slow reaches the middle.
4. Start reversing the second half from slow (handles both odd and even lengths).
5. Use three pointers: prev, temp, and mover to reverse the links.
6. Compare the original first half with the reversed second half.
7. If any values differ, return false.
8. If all values match, return true.*/

class Solution {
    public boolean isPalindrome(ListNode head) {
        if(head == null || head.next == null){
            return true;
        }
        ListNode slow = head;
        ListNode fast = head;
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode prev = null;
        ListNode temp = slow;
        while(temp != null){
            ListNode mover = temp.next;
            temp.next = prev;
            prev = temp;
            temp = mover;
        }
        ListNode first = head;
        ListNode second = prev;
        while( second != null){
            if(first.val != second.val){
                return false;
            }
            first = first.next;
            second = second.next;
        }
        return true;
    }
}
