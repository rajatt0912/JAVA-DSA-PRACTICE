import java.util.Scanner;
public class pattern8{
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
            for(int j=i;j>=1;j--)
            {
                System.out.print(j);
            }
            for (int s=2;s<=i;s++)
            {
                System.out.print(s);
            }
            System.out.println();
        }
    }
}
