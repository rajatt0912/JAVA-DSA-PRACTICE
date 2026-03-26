import java.util.Scanner;
public class loop {
    public static void main(String[]args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number");
        int num = sc.nextInt();
        int n=1,sum=0;
        while(n<=num)
        {
            sum=sum+n;
            System.out.println(sum);
        
            n++;
        }

        
    }
    
}
