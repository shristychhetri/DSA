/*Time Complexity: O(n)
 Space: O(1)*/
class Main {

    public static Node insertAtFront(Node head, int x) {
        Node temp = new Node(x);

        if (head == null) {
            head = temp;
            return head;
        } else {
            temp.next = head;
            head = temp;
            return head;
        }
    }

    public static void printList(Node head) {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }

    public static void main(String[] args) {

        Node head = new Node(10);
        head.next = new Node(25);
        head.next.next = new Node(30);
        head.next.next.next = new Node(40);

        head = insertAtFront(head, 5);

        printList(head);
    }
}

class Node {
    int data;
    Node next;

    Node(int x) {
        data = x;
        next = null;
    }
}
