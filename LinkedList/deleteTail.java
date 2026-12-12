///tc -> O(n) sc is O(1)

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
//striver approach
class Solution {
    public Node removeLastNode(Node head) {
        // code here
        Node temp = head;
        if(head == null || head.next == null){
            return null;
        }
        while(temp.next.next != null){
            temp = temp.next;
        }
        temp.next = null;
        return head;
    }
}

// with two pointer approach(mine)

class Solution {
    public Node removeLastNode(Node head) {
        // code here
        Node temp = head;
        Node mover = head;
        if(head == null || head.next == null){
            return null;
        }
        while(temp.next!= null){
            mover = temp;
            temp = temp.next;
        
        if(temp.next == null){
            mover.next = null;
            break;
        }
        }
        return head;
    }
}
