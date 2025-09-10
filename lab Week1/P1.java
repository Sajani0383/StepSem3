import java.util.Scanner;
public class P1 {
    public static int findLength(String s) {
        int count = 0;
        try {
            while (true) {
                s.charAt(count);
                count++;
            }
        } catch (StringIndexOutOfBoundsException e) {
        }
        return count;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = sc.next(); // takes one word input
        int customLength = findLength(input);
        int builtInLength = input.length();
        System.out.println("Length (user-defined method) = " + customLength);
        System.out.println("Length (built-in method) = " + builtInLength);
    }
}
