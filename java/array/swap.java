public class swap {
    
    static void doswap(int a,int b)
    {
        System.out.println("before"+a+b);
       int temp =a;
       a=b;
       b=temp;
       System.out.println("after"+a+b);
    }
public static void main(String[] args) {
    int a=9;
    int b=3;
    int arr[]={1,2,3,4,};

    doswap(a,b);
}
    
}
