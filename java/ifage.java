import java.util.Scanner;
public class ifage 
{
    public static void main(String[]args){
    Scanner sc = new Scanner (System.in);
    System.out.println("enter your number");
    int a =sc.nextInt();
    if(a % 2 == 0 &&  a % 3==0)
    {
        System.out.println ("valid ;"+a);
    }
}
   }   

