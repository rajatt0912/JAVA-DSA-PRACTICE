public class gcd {
    
    public static void main(String[] args) {
        int x =6,y=3;
        for (int i=0;i<=x;i++)
        {
            if(x%i==0&&y%i==0)
            {
                System.out.println(i);
            }
        }
    }
}
