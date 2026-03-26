
import java.util.*;
public class degree {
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

   static int[][] transposemat( int [][]matrix, int r, int c)
   {
    int[][] ans = new int[r][c];
    for (int i=0 ;i<r;i++)
    {
         for(int j=0 ; j<c;j++)
         {
          ans[i][j]= matrix[j][i];
         }
   }
   return ans;
    
}
   static void rotate(int [][]matrix ,int n)
   {
    transposemat(matrix,n,n);

    for(int i=0;i<n;i++)
    {
        reverse(matrix[i]);
    }

   }
  static void reverse(int [] arr)
  {
  
      int i=0,j=arr.length-1;
    while (i < j) {
                
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;

        
        i++;
        j--;
    }
 }

public static void main(String[]args)
{
    Scanner sc =new Scanner(System.in);
    System.out.println("enter your rows and column");
    int r=sc.nextInt();
    int c =sc.nextInt();
    int[][] matrix = new int[r][c];
    System.out.println("enter your value");
    for (int i=0 ;i<r;i++)
    {
         for(int j=0 ; j<c;j++)
         {
        matrix[i][j]=sc.nextInt();
    }
}

System.out.println("your matrux");
printmatrix(matrix);
 


rotate(matrix,r);
System.out.println("after rotation");

printmatrix(matrix);

}
}





