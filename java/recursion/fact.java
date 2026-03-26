

public class fact {
    static int factorial(int n)
   {
          if(n==0)
          {
         
            return  1;
          }


          
             int value =factorial(n-1);
             int factt= n*value;
            
          return factt;
   }
    public static void main(String[] args) {
      System.out.println(factorial(5));
    }
}
