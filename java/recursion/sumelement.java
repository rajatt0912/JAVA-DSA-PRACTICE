public class sumelement {
    

    

    static  int findsum(int  []arr, int idx)
        {
            if (idx == arr.length-1)
            
                return arr[idx];
            
            
            int k= findsum(arr, idx+1);
          
            return k + arr[idx];
        }
        public static void main(String[] args) {
             int []arr={3,5,11,6,9,3,1};
             System.out.println(findsum(arr, 0));
          
        }
    }

