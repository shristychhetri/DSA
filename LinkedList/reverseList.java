// tc -> O(n) and sc-> O(1)


class Solution {
    Node reverseList(Node head) {
        // code here
        Node prev = null;
        Node temp = head;
        while(temp != null){
            Node mover = temp.next;
            temp.next = prev;
            prev = temp;
            temp = mover;
        }
        return prev;
    }
}
