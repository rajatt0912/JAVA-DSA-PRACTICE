import java.util.Scanner;
public class pattern7{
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
            for(int j=1;j<=i;j++)
            {
                System.out.print(i + " ");
            }
            System.out.println();
        }
    }
}

