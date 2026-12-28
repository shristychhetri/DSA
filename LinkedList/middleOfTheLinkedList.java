/*two pass approach where we use length and do length/2 + 1
 tc-> O(n) sc => O(1)*/


class Solution {
    public ListNode middleNode(ListNode head) {
        if(head == null){
            return null;
        }
        int length = 0;
        ListNode temp = head;
        while(temp != null){
            temp = temp.next;
            length++;
        }
        int k = (length/2) + 1;
         int count = 1;
         temp = head;
         while(count != k){
            temp = temp.next;
            count++;
         }
         return temp;
    }
}
