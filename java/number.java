//1 2 3 4 5
import java.util.Scanner;
public class number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your number");
        int n=sc.nextInt();
        int first =0;

        while(n>0)
        {
            n=n/10;
            first++;
        }
        System.out.println(first);



    }
    
}
