import java.util.*;
public class armstrong {
    public static void main(String[]args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your number ");
        int n=sc.nextInt();
        int origin=n;
        int sumi=0;
        while(n>0)
        {
            int remin=n%10;
            sumi=sumi+(remin*remin*remin);
            n=n/10;
        }

        if(origin==sumi)
        {
            System.out.println("armstrong");
        }
        else{
            System.out.println("not armstrong");
        }
    }
    
}
