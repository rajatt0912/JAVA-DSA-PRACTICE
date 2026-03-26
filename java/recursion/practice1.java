import java.util.*;
public class practice1 {
    static int  find(int n)
    {
       if (n==0)
       {
        return;
       }
       return find(n-1);
       


       }
    public static void main(String[] args) {
        Scanner sc =new Scanner (System.in);
        System.out.println("entr your number ");
        int n=sc.nextInt();
         System.out.println(find(n));
        
}
    
}

