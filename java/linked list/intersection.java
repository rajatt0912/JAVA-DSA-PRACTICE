public class intersection {

    public static  int findlength(Node head)
    {
        int count=0;
        while (head != null) 
        {
            count++;
            head=head.next;
            }
            return count;
     }
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data =data;
        }

    }
    public static void main(String[] args) {
        Node a=new Node(5);
    }

    
}
