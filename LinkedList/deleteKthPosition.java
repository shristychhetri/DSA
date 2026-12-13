/* points to keep in mind*/

/*1. Empty linked list: If head == null, return null.
2. Invalid position: If k < 1 or k > length, return the original head.
3. Delete head: If k == 1, update head = head.next.
4. Delete tail: If k == length, make the second-last node's next = null.
5. Delete middle node: Use two pointers (temp and mover) and update mover.next = temp.next.
Positions are 1-based.
- Time Complexity: O(n).
-  Space Complexity: O(1).*/

class Node {
    int data;
    Node next;
    Node(int d) {
        this.data = d;
        this.next = null;
    }
}

class Solution {
    int LengthOfLL(Node head){
            Node temp = head;
            int count = 0;
            while( temp != null){
                temp = temp.next;
                count++;
            }
            return count;
        }
    Node deleteNode(Node head, int x) {
         if(head == null) {
            return null;
        }
        // code here
        
        int length = LengthOfLL(head);
        
       
        
        if( x < 1 ||  x > length){
            return head;
        }
        
        //deleting the head
        if( x==1){
            head =  head.next;
            return head;
        }
        
        //deleting the tail;
        if( x== length){
            Node temp = head;
            Node mover = temp;
            while(temp.next != null){
                mover = temp;
                temp = temp.next;
            }
            mover.next = null;
            return head;
        }
        
        //deleting from a specific position
        if( 1 < x && x < length){
            Node temp = head;
            Node mover = temp;
            int count = 1;
            while( count != x){
                mover = temp;
                temp = temp.next;
                count++;
            }
            mover.next = temp.next;
            
        }
        return head;
        
    }
}
