class factorial{
    void  newfact()

    {
         int fact =1;
        for( int i=1;i<=5;i++)
        {
            fact =fact*i;
        }
        System.out.println(fact);
    
        
    }
}



public class fact {
    public static void main(String[] args) {
        factorial obj = new factorial();
        obj.newfact();
    }
}
