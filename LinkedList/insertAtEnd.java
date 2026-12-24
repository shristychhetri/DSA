/*tc- > O(n)
sc -> O(1)*/

class Main {
    public static Node insertAtEnd(Node head){
        Node tailnode = new Node(10);
        if(head == null){
            head = tailnode;
            return head;
        }
        Node temp = head;
        while(temp.next != null){
            temp = temp.next;
        }
        temp.next = tailnode;
        return head;
    }
    public static void main(String[] args) {
        Node head = new Node(24);
        head.next = new Node(30);
        head.next.next = new Node(40);
        head = insertAtEnd(head);
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }
}

class Node{
    int data;
    Node next;
    Node (int data){
        this.data = data;
        this.next =  null;
    }
}
