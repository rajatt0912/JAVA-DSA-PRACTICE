import java.util.Scanner;
public class armstrong {
 public static void main(String[] args) {
    Scanner sc =new Scanner(System.in);
    int n= sc.nextInt();
    int t,sum=0;
    while(n>0)
    {
        n=n%10;
        t=n*n*n;
        sum =sum+t;
        System.out.println(sum);
    }
   
 }    
}
