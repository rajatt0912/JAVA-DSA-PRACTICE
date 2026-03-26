public class swapusing {

    
    
        static void doswap(int a,int b)
        {
            System.out.println("before"+a+  "before"+b);
           a=a+b;
           b=a-b;
           a=a-b;
          
           System.out.println("after"+a+"after"+b);
        }
    public static void main(String[] args) {
        int a=11;
        int b=13;
      
    
        doswap(a,b);
    }
        
    }
    

