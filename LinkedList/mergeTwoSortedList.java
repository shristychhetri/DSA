/*tc => O(n+m) and sc => O(1)*/

class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        
        if(list1 == null ){
            return list2;
        }
        if(list2 ==null){
            return list1;
        }
        ListNode temp1 = list1;
        ListNode temp2 = list2;
        ListNode head;
        ListNode mover;
        if(temp1.val< temp2.val){
            head = temp1;
            mover = temp1;
            temp1= temp1.next;
        }
        else{
            head = temp2;
            mover = temp2;
            temp2 = temp2.next;
        }
        while(temp1 !=null && temp2 != null){
            if(temp1.val < temp2.val){
                mover.next = temp1;
                mover = temp1;
                temp1 = temp1.next;
            }
            else{
                mover.next = temp2;
                mover = temp2;
                temp2 = temp2.next;
            }
        }
        if (temp1 != null && temp2 == null){
            mover.next = temp1;
        }
         if (temp1 == null && temp2 != null){
            mover.next = temp2;
        }
        return head;
    }
}
