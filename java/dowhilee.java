import java.util.Scanner;
public class dowhilee {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int a=sc.nextInt();
        int sum=0;
         
        do{
            sum=sum+a;
           
            a=sc.nextInt(); 
        }
        
        
        while(a!=-1);
        // {
          //  sum=sum+a;
           
            //a=sc.nextInt();

         //}
         System.out.println(sum);
    }
    
}
