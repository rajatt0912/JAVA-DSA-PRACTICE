public class middle2 {
    

    

    public static void display(Node head)
    {
        Node temp=head;
        while(temp!=null)
        {
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
        System.out.println();
    }
    public  static Node reverse(Node head)
    {
        Node prev =null;
        Node agla =null;
        Node curr=head;
        while(curr!=null)
        {
            agla=curr.next;
            curr.next=prev;
            prev=curr;
            curr=agla;
        }
        return prev;
    }
    public static Node middle(Node head){
        Node slow =head;
        Node fast=head;
        while(fast.next.next!=null&&fast.next!=null)
        {
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow;
    }
   
    public static boolean ispalindrome(Node head){
        Node slow1=middle(head);
        Node temp2=reverse(slow1.next);
        slow1.next=temp2;
       
        Node p1=head;
        Node p2=slow1.next;
        while(p2!=null)
        {
            if(p1.data!=p2.data)
            return false;
            p1=p1.next;
            p2=p2.next;
            
        }
        return true;
    }
   
    public static class Node
    {
        int data;
        Node next;
        Node(int data){
            this.data=data;
        }
    }
    public static void main(String[] args) {
        Node a =new Node(5);
        Node b=new Node(4);
        Node c =new Node(1);
        Node d =new Node(1);
        Node e=new Node(4);
        Node f =new Node(5);
        a.next=b;
        b.next=c;
        c.next=d;
        d.next=e;
        e.next=f;
        display(a);
        System.out.println(ispalindrome(a));
         
       

    }
    
}

