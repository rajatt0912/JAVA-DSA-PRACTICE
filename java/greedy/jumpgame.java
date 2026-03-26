
public class jumpgame {
    public static boolean reachjump(int[] arr)
    {
        int maxgo=0;
        for(int i=0;i<arr.length;i++)
        {
            if(i>maxgo) return false;

            maxgo=Math.max(maxgo, i+arr[i]);
        }
        return true;

    }
    public static void main(String[] args) {
        int[] arr={1,3,2,4,2,4};
     boolean result=reachjump(arr);
     System.out.println(result);
    }
}
