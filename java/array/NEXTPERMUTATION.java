import java.util.Scanner;
import java.util.Arrays;


public class NEXTPERMUTATION {
    
 
    
    static void nextPermutation(int[] arr) {
        int n = arr.length;
        int i = n - 2;
        
        // Step 1: Find first index i such that arr[i] < arr[i + 1]
        while (i >= 0 && arr[i] >= arr[i + 1]) {
            i--;
        }
        
        if (i >= 0) {
            int j = n - 1;
            // Step 2: Find index j such that arr[j] > arr[i]
            while (arr[j] <= arr[i]) {
                j--;
            }
            // Step 3: Swap arr[i] and arr[j]
            swap(arr, i, j);
        }
        
        // Step 4: Reverse from i+1 to end
        reverse(arr, i + 1, n - 1);
    }
    
    static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    
    static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            swap(arr, start, end);
            start++;
            end--;
        }
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter size of array:");
        int n = sc.nextInt();
        
        int arr[] = new int[n];
        System.out.println("Enter elements of array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        
        nextPermutation(arr);
        
        System.out.println("Next Permutation:");
        System.out.println(Arrays.toString(arr));
        
        sc.close();
    }
}


