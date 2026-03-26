class arrays{
    void maxarray()
    {
        
        int arr[] ={1,5,3};
           int ans =0;
           int t=0,f=5;
        for(int i=0;i<3;i++)
        {
            
            if(f==arr[i])
            {
            t=i;
            }
        }
            System.out.println("found"+t);
        
        

    }
}
public class find{
    public static void main(String[] args) {
        arrays obj = new arrays();
      
        obj.maxarray();
    }
}
