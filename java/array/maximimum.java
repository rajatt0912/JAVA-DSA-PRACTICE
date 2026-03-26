class arrays{
    void maxarray()
    {
        
        int arr[] ={1,5,3};
           int ans =0;
        for(int i=0;i<3;i++)
        {
            
            if(arr[i]>ans)
            {
                ans =arr[i];
            }
        }
            System.out.println("max"+ans);
        
        

    }
}
public class maximimum {
    public static void main(String[] args) {
        arrays obj = new arrays();
        obj.maxarray();
    }
}