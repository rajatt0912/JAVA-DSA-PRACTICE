

public class fibonacci {

    static int fibonaccifind(int n)
   {
    if(n==0)
    return 0;
    else if(n==1)
    return 1;


    int p=fibonaccifind(n-1);
    int r=fibonaccifind(n-2);

    int  self= p+r; 
return self;
   }

   public static void main(String[] args) {
    System.out.println(fibonaccifind(6));
   }

}
