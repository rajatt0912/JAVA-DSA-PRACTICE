import java.util.*;
public class seriessum {


 
     static int  find(int n)
    {
        if(n==0)
        return  0;
       

       if(n%2==0)
       {
         return find(n-1)-n;
       }
       else{
          return find(n-1)+n;
       }
       


       }
    public static void main(String[] args) {
        Scanner sc =new Scanner (System.in);
        System.out.println("entr your number ");
        int n=sc.nextInt();
         System.out.println(find(n));
        
}
    
}
