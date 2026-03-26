import java.util.Scanner;
public class pattern5{
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("enter");
        int r =sc.nextInt();

        for(int i=1;i<=r;i++)
        {
            for(int p=1;p<=i;p++)
            {
                System.out.print("*");
            }
            for(int j=1;j<=2*(r-i);j++)
            {
                System.out.print(" ");
            }
            for(int k=1;k<=i;k++)
            {
                System.out.print("*");
            }
        System.out.println();
        }
        for(int i=r;i>=1;i--)
        
        {
            for(int p=1;p<=i;p++)
            {
                System.out.print("*");
            }
            for(int j=1;j<=2*(r-i);j++)
            {
                System.out.print(" ");
            }
            for(int k=1;k<=i;k++)
            {
                System.out.print("*");
            }
        System.out.println();
        }
    }
}

       