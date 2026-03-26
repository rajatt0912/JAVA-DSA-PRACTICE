
public class ratmaze2direction {
    public static int findwaymaze(int sr,int sc,int re,int ce )
    {
        if(sr>re||sc>ce) return 0;
        if(sc==ce||sc==ce) return 1;
       int godown=findwaymaze(sr+1, sc, re, ce);
       int goleft=findwaymaze(sr, sc+1, re, ce);
        int total=godown+goleft;
            
        return total;

    }
     public static void main(String[]args)
     {
        int rows=2;
        int columns=2;
        System.out.println(findwaymaze(1,1,rows,columns));
     }
    
}
