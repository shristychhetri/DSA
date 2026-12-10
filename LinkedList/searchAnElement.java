
//searching an element in a linkedlist

class Main {

    public static int checkIfElement(Node head, int target){
        Node temp = head;
        while(temp != null){
            if(temp.data == target){
                return 1;
            }
            temp = temp.next;
        }
        return 0;
    }
    public static void main(String[] args) {
        Node head = new Node(20);
            head.next = new Node(30);
        head.next.next = new Node(30);
        head.next.next.next = new Node(40);
        int target = 30;
        System.out.print(checkIfElement(head, target));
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
