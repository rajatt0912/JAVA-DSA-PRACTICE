

public class pow {
    static  int poww(int p,int q)
    {
        if(q==0)
        {
            return 1;
        }

        return poww(p, q-1)*p;
    }
    public static void main(String[] args) {
        System.out.println(poww(2, 4));
    }
    
}
