import java.util.Scanner;

class algee {
 

 int add(int a,int b)
 {
    int c=a+b;
    return c;
 }
}
     

 public class mainn{
    
   public static void main (String[] args) {
        algee obj1 = new algee();
        Scanner sc = new Scanner(System.in); 
         int a =sc.nextInt();
           int b= sc.nextInt();
           System.out.println("enter is");
            int p = obj1.add(a,b);
            System.out.println(p);
        
      }
   }


    



    
