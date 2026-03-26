public class displaylinked {


    public  static class  Node{
        int data;
        Node next;
        Node prev ;
        Node(int data)
        {
            this.data=data;
        }
    }
    public static class linkedlist{
        Node head =null;
        Node tail =null;

        void insertathead()
        {
            Node t=new Node (val);
            t.next =head;
            head.prev =t;
            head=t;
           

        }
            void  display()
       {
        Node temp =head ;
        while (temp !=null)
        {
        System.out.println(head.data);
        temp = temp.next;
        
       

       }
    }    

    }
    public static void main(String[] args) {
       linkedlist ll =new linkedlist();
       ll.insertathead(Node head ,20);
       ll.insertathead(9);
       ll.display();

        



    }
    

