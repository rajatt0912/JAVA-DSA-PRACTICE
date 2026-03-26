public class findindices {
    

    
        static  void findmax(int  []arr, int idx ,int k )
            {
                if (idx >= arr.length)
                
                    return;
                    int b=0;
                if(arr[idx]==k)
                {
                  System.err.print(idx +" ");

                }  
                
                    findmax(arr, idx+1,k);
                
                }
            public static void main(String[] args) {
                 int []arr={6,6,6,6};



                 findmax(arr, 0, 6);
              
            }
        }
    
