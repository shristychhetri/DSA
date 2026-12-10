//Traversing When we create linkedList by our own
class Main {
    public static void main(String[] args) {
        Node head = new Node(20);
            head.next = new Node(30);
        head.next.next = new Node(30);
        head.next.next.next = new Node(40);
        Node temp = head;
        while(temp!= null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
       
}
}

class Node{
    int data;
    Node next;
    Node(int data){
        this.data = data;
        this.next = null;
    }
}


//traversing when linkledlist is already given
