import java.util.Scanner;
public class prime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your number");
        int n=sc.nextInt();
        for(int i=2;i<n;i++)
        {
            if(n<=3)
            {
                System.out.println("prime");
                break;
            }else if(n%i==0){
                System.out.println("not prime");
                break;
            }else{
                System.out.println("prime");
            }
        }    
    }
}
