public class target {
    static  int findmax(int  []arr, int idx)
        {
            if (idx == arr.length-1)
            
                return arr[idx];
            
            
            int k= findmax(arr, idx+1);
            if(arr[idx]>k)
            {
                return arr[idx];
            }else{
                return k;
            }
        }
        public static void main(String[] args) {
             int []arr={3,5,11,6,9};
             System.out.println(findmax(arr, 0));
          
        }
    }
}
