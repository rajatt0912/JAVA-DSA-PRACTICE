public class countsort {
      static int[] dofreq(int[]arr)
      {
             int[]count= new int[5];
             for(int i=0;i<arr.length;i++)
             {
                for(int j=0;j<arr.length;j++)
                {
                    if(arr[i]==arr[j])
                    {
                        same ++;
                    }
                }
             }
      }
      public static void main(String[] args) {
        int[] arr={4,3,1,5,3,1,3,5};

      }


}
