import java.util.*;
public class multiply {
     static void find(int n,int k)
    {
        if(k==0)
        return;
       

       find(n, k-1);
       System.out.println(n*k);

      
          

        


    }
    public static void main(String[] args) {
        Scanner sc =new Scanner (System.in);
        System.out.println("entr your number ");
        int n=sc.nextInt();
        int k=sc.nextInt();
        find(n, k);
    }
}

