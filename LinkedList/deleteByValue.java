//check notebook for understanding
class Main {
    public static Node deleteByValue(Node head, int val){
        //what if head node is null
        if(head == null){
            return null;
        }
        //what if value is head data
        if(val == head.data){
            head = head.next;
            return head;
        }
        //checking for a speficic position and tail and what if value not found
        Node temp = head;
        Node mover = temp;
        while(temp != null){
        if(val == temp.data){
            mover.next = temp.next;
            return head;
        }
              mover = temp;
            temp = temp.next;
        }
       return head;
    }
