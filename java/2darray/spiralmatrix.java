import java.util.*;
public class spiralmatrix {
    static void printmatrix(int [][]matrix)
   {
    for (int i=0 ;i<matrix.length;i++)
    {
         for(int j=0 ; j<matrix[i].length;j++)
         {
            System.out.print(matrix[i][j] +" ");
         }
         System.out.println();
    }
}
static int[][] printpascal(int n)
    {
        int [][] matrix = new int[n][n];
        int toprow =0 ,bottomrow =n-1,leftcol=0,rightcol=n-1;
        int totalelement =1;
        
        while(totalelement <= n*n)
        {
            for(int j =leftcol;j<=rightcol&&totalelement<n*n;j++)
            {
                matrix[toprow][j] = totalelement ++;
            }
            toprow ++;

            for(int i =toprow;i<=bottomrow&&totalelement<n*n;i++)
            {
                matrix[i][rightcol] = totalelement ++;
            }
             rightcol --;

             for(int j =rightcol;j>=leftcol&&totalelement<n*n;j--)
            {
                matrix[bottomrow][j] = totalelement ++;
            }
             bottomrow --;

             for(int i =bottomrow ;i>=toprow&&totalelement<n*n;i--)
            {
               matrix[i][leftcol] = totalelement ++;
            }
               leftcol++;
        }
      return matrix;
    }

 public static void main(String[]args)
{
    Scanner sc =new Scanner(System.in);
    System.out.println("enter your number ");
    int n=sc.nextInt();
  
    printpascal(n);

    int [][] matrix =printpascal(n);
    printmatrix(matrix);
    
}
}

