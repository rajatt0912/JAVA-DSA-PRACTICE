
public class basic {
     public static class Nod
     {
        int data;
        Nod next;
        Nod (int data)
        {
            this.data =data;
        }
     }
   public static void main(String[]args)
   {
    Nod a=new Nod (3);
    Nod b=new Nod (5);
    Nod c =new Nod (6);
    Nod d=new Nod(9);
    Nod e=new Nod (1);


    a.nex =b;
    b.nex =c;
    c.nex =d;
    d.nex=e;


    System.out.println(a.next.data);

   }
}
