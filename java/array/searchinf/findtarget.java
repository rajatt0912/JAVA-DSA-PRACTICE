

public class findtarget {
    static int dosearch(int []arr,int target)
    {
        int n=arr.length;
        int st=0;
        int end=n-1;
        int ans=-1;
        while (st>=end)
        {
             int mid=st+(end-st)/2;
             if(arr[mid]>target)
             {
               
                end=mid-1;
                ans=mid;
             }
             else if(arr[mid]<target)
             {
                  
                   st=mid+1;
                   ans=mid;
             }

             }
             return ans;
        } 
          public static void main(String[] args) {
            int arr[]={3,4,5,1,2};
            int target=4;
            System.out.println(dosearch(arr, target));
          }  
        }
    

