import java.util.Scanner;
class construct 
{
    int a;
    int b;
    construct(int x,int y)
    {
        System.out.println("construct call is");
       a=x;
       b=y;
    }
    int add ()
    {
        return a+b; 
    }
    int sub()
    {
        return a-b;
    }
    int mult()
    {
        return a*b;
    }


}


public class Main2 {
    public static void main(String[] args) {
        
        Scanner sc =new Scanner(System.in);
        int u= sc.nextInt();
        int m= sc.nextInt();
        construct obj = new construct(u,m);
        System.out.println("sum");
        int ans =obj.add();
        System.out.println(ans);
    }
    
}
