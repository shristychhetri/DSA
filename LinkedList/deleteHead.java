// tc -> O(1) and sc-> O(1)

class Node
{
    int data;
    Node next;

    Node(int data)
    {
        this.data = data;
        this.next = next;
    }
} 

class Solution {
    public Node deleteHead(Node head) {
        // code here
        if(head == null){
            return null;
        }
        if(head.next == null){
            return null;
        }
        else{
          Node temp = head;  // to store the reference of prev head somewhere in the memory
          head = head.next;
        }
        return head;
    }
}
