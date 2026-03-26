import java.util.Scanner;
import java.util.Arrays;

public class countingbits {
    static int[] countBits(int n) {
        int[] ans = new int[n + 1];
        
        for (int i = 1; i <= n; i++) {
            ans[i] = ans[i /2] + (i %2);  // i>>1 = i/2, i&1 = i%2
        }
        
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter a number n:");
        int n = sc.nextInt();
        
        int[] ans = countBits(n);
        
        System.out.println("Counting Bits Array:");
        System.out.println(Arrays.toString(ans));
        
        sc.close();
    }
}


