import java.util.*;
public class FirstNonRepeating {
    public static char findFirstNonRepeating(String s) {
        int[] freq = new int[256];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i)]++;
        }
        for (int i = 0; i < s.length(); i++) {
            if (freq[s.charAt(i)] == 1) return s.charAt(i);
        }
        return '\0';
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.printf("Enter a string: ");
        String s = sc.nextLine();
        char result = findFirstNonRepeating(s);
        if (result == '\0')
            System.out.printf("\nFirst Non-Repeating Character : None\n");
        else
            System.out.printf("\nFirst Non-Repeating Character : %c\n", result);
        sc.close();
    }
}

