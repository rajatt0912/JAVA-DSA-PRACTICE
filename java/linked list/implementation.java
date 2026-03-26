public class implementation {
    
    
    public static class Node{
        int data;
        Node next;
        Node(int data)
        {
        this.data=data;
    }
}
    public static class linkedlist
    {
        Node head =null;
        Node tail =null;
        void  insertatend(int val)
        {
            Node temp=new Node(val);
            if(head==null)
            {
                head =temp;
                tail=temp;

            }else{
                tail.next=temp;
                tail=temp;
            }
        }
        void  insertatfirst(int val)
        {
            Node temp=new Node(val);
            if(head==null)
            {
                head =temp;
                tail=temp;

            }else{
                temp.next=head;
                head=temp;
            }
        }
        void deleteindex(int idx)
        {
            Node temp =head;
            for(int i=1; i<=idx-1;i++)
            {
                temp=temp.next;

            }
            temp.next=temp.next.next;
            tail=temp;
        }

         void display()
        {
            Node temp =head;
            while (temp!=null) {
                System.out.println(temp.data);
                temp =temp.next;
        } 
    }
}


public static void main(String[] args) {
      linkedlist ll =new linkedlist();
      ll.insertatend(1);
      ll.insertatend(2);
      ll.insertatend(3);
      ll.insertatfirst(6);
      ll.deleteindex(1);
      ll.display();
        
    }
}

