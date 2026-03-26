

public class ratmaze4direction {
    public static void ratmazego(int sr,int sc,int er,int ec, String s,boolean[][] isvalid,int[][]maze)
    {
        if(sr<0||sc<0)return;
        if(sr>er||sc>ec)return;
        if(sr==er&&sc==ec)
        {
            System.out.println(s);
            return;
        }
         if(maze[sr][sc]==0) return;
         if(isvalid[sr][sc]==true) return;

         isvalid[sr][sc]=true;

         ratmazego(sr, sc+1, er, ec, s+"R", isvalid, maze);
         ratmazego(sr+1, sc, er, ec, s+"D", isvalid, maze);
         ratmazego(sr, sc-1, er, ec, s+"L", isvalid, maze);
         ratmazego(sr-1, sc, er, ec, s+"U", isvalid, maze);
         isvalid[sr][sc]=false;
         

    }
    public static void main(String[]args)
    {
        int row=5;
        int column =3;
        int [][]maze={{1,0,1,1},
                      {1,1,1,1},
                      {1,0,1,1},
                       {1,1,0,1}}; 
         boolean[][] isvalid = new  boolean[row][column];                
         ratmazego(0,0,row-1,column-1,"",isvalid,maze);              
    }
    
    
}
