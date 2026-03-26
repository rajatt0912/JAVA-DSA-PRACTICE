

public class compressed {
    public static void main(String[] args) {
        String str ="aaabccdddee";
        String ans = "" + str.charAt(0);
           int count =1;
        for(int i=1 ;i<str.length();i++)
        {
            char prev =str.charAt(i-1);
            char next =str.charAt(i);
            if(prev == next)
            {
                count ++;
                
            }else{
               if(count>1)
                ans =ans + count;
                count =1;
                ans =ans + next;
               }

            }
            if(count>1)
            ans =ans +count;
            System.out.println(ans);
        }
    }
