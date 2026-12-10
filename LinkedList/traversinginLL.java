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
class Main {
    public static Node convert2LL(int arr[]){
        Node head = new Node(arr[0]);
        Node mover = head;
        for(int i=1; i<arr.length; i++){
            Node temp = new Node(arr[i]);
            mover.next = temp;
            mover = temp;
        }
        return head;
    }
    public static void main(String[] args) {
        int arr[] = {12, 4, 6 ,7};
        Node head = convert2LL(arr);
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
