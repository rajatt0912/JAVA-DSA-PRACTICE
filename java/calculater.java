import java.util.Scanner;
public class calculater {
    public static void main(String[]args)
    {
        Scanner sc = new Scanner(System.in);
       System.out.println("Enter yiur principle");
       float p = sc.nextFloat();
       System.out.println("Enter yiur rate");
       float r = sc.nextFloat();
       System.out.println("Enter yiur time");
       float t = sc.nextFloat();

       float si = (p*r*t)/100;
        System.out.println("the si is :"+si);
       
       
       

    }
    

}
