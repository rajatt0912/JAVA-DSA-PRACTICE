import java.util.Scanner;
public class reverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your number");
        int n=sc.nextInt();
        int p;

        while(n>0)
        {
            p=n%10;
            System.out.print(p);
            n=n/10;
        }
    }
}
