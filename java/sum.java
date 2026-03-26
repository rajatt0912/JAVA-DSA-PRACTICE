import java.util.Scanner;
public class sum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your number");
        int n=sc.nextInt();
        int sum =0,p;

        while(n>0)
        {
            p=n%10;
            sum=sum+p;
            n=n/10;
        }
        System.out.println(sum);
    }
}


        