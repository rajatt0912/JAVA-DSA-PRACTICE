public class binary {
    static void  dosearch(int [] arr,int t)
    {
        int n=arr.length;
        int strt=0;
        int end =n-1;
        while(strt<=end)
        {
            int mid= (strt+end)/2;
            
            if(arr[mid]==t)
            {
              System.out.println(mid);
              break;
            }
            else if(arr[mid]<t)
            {
                strt=mid+1;

            }else{
                end =mid-1;
            }

        }
       
        
        
    }
    public static void main(String[] args) {
        int[] arr ={1,2,3,4,5};
        int t=5;
         dosearch(arr, t);
         
    }
}
