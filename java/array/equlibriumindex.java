import java.util.Scanner;
public class equlibriumindex {
    static int findEquilibriumIndex(int[] arr) {
            int totalSum = 0;
            for (int num : arr) {
                totalSum += num;
            }
    
            int leftSum = 0;
            for (int i = 0; i < arr.length; i++) {
                totalSum -= arr[i]; // Now totalSum is the right sum for index i
    
                if (leftSum == totalSum) {
                    return i; // Found the equilibrium index
                }
    
                leftSum += arr[i];
            }
    
            return -1; // No equilibrium index found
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
            
            int index = findEquilibriumIndex(arr);
            
            if (index != -1) {
                System.out.println("Equilibrium index found at position: " + index);
            } else {
                System.out.println("No equilibrium index found.");
            }
            
            sc.close();
        }
    }
    

