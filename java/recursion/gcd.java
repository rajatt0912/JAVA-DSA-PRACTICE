import java.util.*;
public class gcd {
      static int  findgcd(int x,int y)

    {
        if (y==0)
        {
            return x;
        }

        return findgcd(y,x%y);

    
       


       }
    public static void main(String[] args) {
        Scanner sc =new Scanner (System.in);
        System.out.println("entr your number ");
        int x=sc.nextInt();
        int y=sc.nextInt();

         System.out.println(findgcd(x, y));
        
}
    
}

