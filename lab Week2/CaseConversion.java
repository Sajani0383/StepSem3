import java.util.Scanner;
public class CaseConversion {
    public static char toUpper(char ch) {
        if (ch >= 'a' && ch <= 'z') {
            return (char)(ch - 32);
        }
        return ch;
    }
    public static char toLower(char ch) {
        if (ch >= 'A' && ch <= 'Z') {
            return (char)(ch + 32);
        }
        return ch;
    }
    public static String convertToUpper(String text) {
        String result = "";
        for (int i = 0; i < text.length(); i++) {
            result += toUpper(text.charAt(i));
        }
        return result;
    }
    public static String convertToLower(String text) {
        String result = "";
        for (int i = 0; i < text.length(); i++) {
            result += toLower(text.charAt(i));
        }
        return result;
    }
    public static String convertToTitle(String text) {
        String result = "";
        boolean newWord = true;
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch == ' ') {
                result += ch;
                newWord = true;
            } else if (newWord) {
                result += toUpper(ch);
                newWord = false;
            } else {
                result += toLower(ch);
            }
        }
        return result;
    }
    public static boolean compareWithBuiltin(String text) {
        boolean upperMatch = convertToUpper(text).equals(text.toUpperCase());
        boolean lowerMatch = convertToLower(text).equals(text.toLowerCase());
        return upperMatch && lowerMatch;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the text:");
        String text = sc.nextLine();
        String upper = convertToUpper(text);
        String lower = convertToLower(text);
        String title = convertToTitle(text);
        boolean match = compareWithBuiltin(text);
        System.out.println("\nOriginal Text:  " + text);
        System.out.println("Uppercase:      " + upper);
        System.out.println("Lowercase:      " + lower);
        System.out.println("Title Case:     " + title);
        System.out.println("Matches Built-in Upper/Lower? " + match);
    }
}
