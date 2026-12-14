//check notebook for understanding
class Solution {
    public ListNode removeElements(ListNode head, int val) {
        if(head == null){
            return head;
        }
        while (head != null && head.val == val) {
    head = head.next;
}

        ListNode temp = head;
        ListNode mover = temp;
        while( temp != null){
            if(val == temp.val){
                mover.next = temp.next;
                temp = temp.next;
            }
            else{
           mover = temp;
            temp = temp.next;
            }
            
        }
        return head;
    }
}
