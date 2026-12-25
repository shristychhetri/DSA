/*Both approaches are valid. Your pointer logic is sound; just ensure you handle k = length + 1 if the problem allows insertion after the tail.
tc -> O(n)*/


//the Java implementation of Insertion at Kth Position using a counter, without calculating the length separately.
class Solution {
    public Node insertAtPosition(Node head, int k, int x) {

        Node newNode = new Node(x);

        // Insert at head
        if (k == 1) {
            newNode.next = head;
            return newNode;
        }

        Node temp = head;
        int count = 1;

        // Reach the node just before position k
        while (temp != null && count < k - 1) {
            temp = temp.next;
            count++;
        }

        // Invalid position
        if (temp == null) {
            return head;
        }

        // Insert the new node
        newNode.next = temp.next;
        temp.next = newNode;

        return head;
    }
}

//length one approach

class Main {
    public static int lengthOfLL(Node head){
        Node temp = head;
        int count =0;
        while(temp != null){
            temp = temp.next;
            count++;
        }
        return count;
    }
    public static Node InsertAtKth(Node head, int k, int x){
        Node newnode = new Node(x);
        if( k == 1){
            newnode.next = head;
                head = newnode;
            return head;
        }
        int length = lengthOfLL(head);
        if(k < 1 ||  k > length){
            return head;
        }
        if( k > 1 && k<= length){
            Node temp = head;
            Node move = temp;
            int count = 1;
            while( count != k){
                move = temp;
                temp = temp.next;
                count++;
            }
            move.next = newnode;
            newnode.next = temp;
            return head;
        }
    }
