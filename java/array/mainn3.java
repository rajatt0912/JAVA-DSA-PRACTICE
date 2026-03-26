   public class mainn3{
   static  void printarray(int arr[]) {
        for(int i=0;i<arr.length;i++)
        {
            System.out.print(arr[i]);
        }
        System.out.println(); 
    }public static void main(String[] args) {
        int arr[]= new int[4];
        arr[0]=1;
        arr[1]=6;
        arr[2]=8;
        arr[3]=5;

    System.out.println("original array");
       printarray(arr);

       int[] arr_2= arr;
       
        System.out.println("copied array");
       printarray(arr_2);
       
       arr_2[0]=0;

       System.out.println(" original array after change");

       printarray(arr);
       System.out.println("copied array after change");
       printarray(arr_2);
    }
}