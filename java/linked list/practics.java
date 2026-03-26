

public class practics {

    static void display( Node head)
    {
        Node temp =head;
        while (temp!=null) {
            System.out.println(temp.data);
            temp =temp.next;
    } 
}
    public static class Node{
        int data;
        Node next;
        Node(int data)
        {
        this.data=data;
    }
}
public static void main(String[] args) {
    Node a =new Node(5);
    Node b =new Node(5);
    Node c =new Node(5);
    Node d =new Node(5);
    a.next=b;
    b.next=c;
    c.next=d;
    
   display(a);
        
    }
}


