/* Tc -> O(n)
sc -> O(1)*/
class linkedList{
    public static Node insertBeforeGivenNode(Node head, int element, int x){
        new newNode = new newNode(element);
        if(head == null){
       return newNode;
   if(head.data == x){
    newNode.next = head;
    return newNode;
       
Node temp = head;
Node mover = temp;

while(temp.data != x){
    mover = temp;
    temp = temp.next;
    if(temp == null){
    return head;
}
}

mover.next = newNode;
newNode.next = temp;
return head;
}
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
    }
}

