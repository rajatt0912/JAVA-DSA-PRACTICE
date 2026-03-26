

public class assigncookies {
    public static int findchild(int[] greed, int[] size)
    {
      
        int n=greed.length;
        int l=0;
        int m=size.length;
        int r=0;
        while(l<m)
        {
            if(greed[r] <size[l])
            {
                r=r+1;
            } 
            l=l+1;
        }
        return r;
    }
    public static void main(String[] args) {
        int[] greed ={1,5,3,3,4};
        int[] size={4,2,1,2,1,3};
        int k=findchild(greed,size);
        System.out.println(k);
    }
}
