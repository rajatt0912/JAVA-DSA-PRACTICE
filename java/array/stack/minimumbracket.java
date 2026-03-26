import java.util.*;

public class minimumbracket {

static int minBracketsToRemove(String str) {
        Stack<Character> stack = new Stack<>();

        for (int i=0;i<str.length();i++) {
            char ch =str.charAt(i);
            if (ch == '(') {
                stack.push(ch); // Push opening brackets
            } else if (ch == ')') {
                if ( stack.size()>0 && stack.peek() == '(') {
                    stack.pop(); // Found a matching pair
                } else {
                    stack.push(ch); // Unmatched closing bracket
                }
            }
        }

        // The stack now contains only unmatched brackets
        return stack.size();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter bracket string: ");
        String str = sc.nextLine();
        int result = minBracketsToRemove(str);
        System.out.println("Minimum brackets to remove: " + result);
    }
}
