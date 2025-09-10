import java.util.Scanner;
public class P4 {
    public static int[] trimIndices(String s) {
        int start = 0, end = s.length() - 1;
        while (start <= end && s.charAt(start) == ' ') start++;
        while (end >= start && s.charAt(end) == ' ') end--;
        return new int[]{start, end};
    }
    public static String customSubstring(String s, int start, int end) {
        String result = "";
        for (int i = start; i <= end; i++) {
            result += s.charAt(i);
        }
        return result;
    }
    public static boolean compareStrings(String s1, String s2) {
        if (s1.length() != s2.length()) return false;
        for (int i = 0; i < s1.length(); i++) {
            if (s1.charAt(i) != s2.charAt(i)) return false;
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string with spaces: ");
        String s = sc.nextLine();
        int[] indices = trimIndices(s);
        String trimmedCustom = customSubstring(s, indices[0], indices[1]);
        String trimmedBuiltIn = s.trim();
        boolean same = compareStrings(trimmedCustom, trimmedBuiltIn);
        System.out.printf("%-20s: \"%s\"%n", "Original String", s);
        System.out.printf("%-20s: \"%s\"%n", "Custom Trim", trimmedCustom);
        System.out.printf("%-20s: \"%s\"%n", "Built-in Trim", trimmedBuiltIn);
        System.out.printf("%-20s: %s%n", "Both same?", same ? "Yes" : "No");
    }
}
