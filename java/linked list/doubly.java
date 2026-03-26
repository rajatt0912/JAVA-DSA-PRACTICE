public class doubly {
    


    
    
    
        public static class Node{
            int data;
            Node next;
            Node prev;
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
                Node temp =head;
                Node t =new Node(val);
                while(temp.next!=null)
                {
                    temp=temp.next;
                }
                temp.next=t;
                t.prev=temp;


               
            }
            void  insertatfirst(int val)
            {
               Node t =new Node(val);
               head.prev=t;
               
               t.next=head;
               head =t;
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
          
          ll.insertatend(5);
          ll.insertatfirst(6);
         
          ll.display();
            
        }
    }

