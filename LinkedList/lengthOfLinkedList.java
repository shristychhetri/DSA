//Length of a linkedList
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
    private static int lengthOfLL(Node head){
        int count = 0;
        Node temp = head;
        while(temp != null){
             temp = temp.next;
            count ++;
            }
            return count;
        }
    
    public static void main(String[] args) {
       
         int arr[] = {12, 4, 6 ,7};
        Node head = convert2LL(arr);
        System.out.print(lengthOfLL(head));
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
