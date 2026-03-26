public class quicksort {
    static void printarray(int[]arr)
    {
        for(int i=0;i<arr.length;i++)
        {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    static void swap(int[]arr,int x,int y)
    {
        int temp=arr[x];
        arr[x]=arr[y];
        arr[y]=temp;
    }
    static void quicksort(int[]arr,int strt,int end)
    {
        if(strt>=end)return;
        int pi=dopartition(arr, strt, end);
        quicksort(arr, strt, pi-1);
        quicksort(arr, pi+1, end);
    }
    static int  dopartition(int[]arr,int strt,int end)
    {
        int pivot=arr[strt];
        int count=0;
        for(int i=strt+1;i<=end;i++)
        {
            if(pivot>=arr[i])
            {
                count++;
            }
        }
        int pivotidx=strt+count;
        swap(arr,strt,pivotidx );
        int i=strt,j=end;
        while (i<pivotidx&&j>pivotidx) {
             while (arr[i]<=pivot) i++;
                
                while(arr[j]>=pivot) j--;
               if(i<pivotidx&&j>pivotidx){
               swap(arr, i,j );
               i++;
               j--;
             }
    
            }

        return pivotidx;


    }
    public static void main(String[] args) {
        int[]arr={7,4,2,5,13,10,8};
        
        System.out.println("before sorted");
        printarray(arr);

           quicksort(arr, 0, arr.length-1);

        System.out.println("after sorted");
        printarray(arr);
    }
}
