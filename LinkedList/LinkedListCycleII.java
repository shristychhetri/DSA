/* tc => O(n) and sc => O(1)
- Slow (Tortoise) moves one step.
- Fast (Hare) moves two steps.*/

class ListNode {
     int val;
     ListNode next;
     ListNode(int x) {
         val = x;
         next = null;
     }
 }
public class Solution {
    public ListNode detectCycle(ListNode head) {
        if(head == null || head.next == null){
            return null;
        }
        ListNode slow = head;
        ListNode fast = head;
        boolean cycleCheck = false;
      // first loop is for cycle detetction
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
            if(slow == fast){
                slow = head;
                cycleCheck = true;
                break;
            }
            }
      //when cycle is not detected
            if(!cycleCheck){
                return null;
            }
      //when cycle is detected we are returning the start node of the cycle
        while(slow != fast){
            slow = slow.next;
            fast = fast.next;
        }
                 return slow;
        }
    }
