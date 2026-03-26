
public class jumpgamestep {
 public static int reachjump(int[] arr)
    {
        int maxgo=0;
         int end=0;
        int steps=0;
        for(int i=0;i<arr.length-1;i++)
        {
        
        maxgo=Math.max(maxgo, i+arr[i]);
        
        if(i==end)
        {
            steps++;
            end=maxgo;
        }
      
    }
      return steps;
    }
    public static void main(String[] args) {
        int[] arr={2,3,1,4,1,1,7,2};
      int result=reachjump(arr);
     System.out.println(result);
    }
}
   

