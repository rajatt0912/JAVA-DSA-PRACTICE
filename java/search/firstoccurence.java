

public class firstoccurence {
    static int dosearch(int[]arr,int target)
    {
        int n =arr.length;
        int strt=0;
        int end=n-1;
        int fo=-1;
        while (strt<=end) {
            int mid =strt+(end-strt)/2;
            if(arr[mid]==target)
            {
                   fo=mid; 
                   end=mid-1;
            }
            else if(arr[mid]<target)
            {
                strt =mid+1;
            }
            else{
                end =mid-1;
            }
        }
        return fo;
    }
    
    public static void main(String[] args) {
        int[] arr ={1,2,2,5,5,5,5,5,6,6,6};
        int t=5;
         System.out.println(dosearch(arr, t));
    }
}  

