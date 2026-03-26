import java.util.Scanner;
public class pattern6{
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("enter");
        int r =sc.nextInt();

        for(int i=1;i<=r;i++)
        {
            for(int p=1;p<=r-i;p++)
            {
                System.out.print(" ");
            }
            for(int j=1;j<=5;j++)
            {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}

