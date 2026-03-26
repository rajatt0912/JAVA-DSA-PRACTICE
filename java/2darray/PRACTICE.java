import java.util.*;
public class PRACTICE {
   
   static void printarray(int[][]arr)
   {
    for (int i=0 ;i<arr.length;i++)
    {
         for(int j=0 ; j<arr.length;j++)
         {
            System.out.print(arr[i][j] +" ");
         }
         System.out.println();
    }
   }
   
   static void printdiagnol(int[][]arr)
   {
    


            int size = arr.length; 
        System.out.println("Secondary");

        for (int i = 0; i < size; i++) {
            System.out.print(arr[i][size - 1 - i] + " ");
            
           
         }
         
    }
   
   
   
  
   



   public static void main(String[] args) {
    int [][] arr={{1,5,6},{7,9,11},{8,1,1}};
    printarray(arr);
    printdiagnol(arr);
   
   }
}
