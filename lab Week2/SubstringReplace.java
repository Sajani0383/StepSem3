import java.util.Scanner;
public class SubstringReplace {   
    public static int[] findOccurrences(String text, String sub) {
        int[] positions = new int[text.length()];
        int count = 0;
        int index = text.indexOf(sub);
        while (index != -1) {
            positions[count++] = index;
            index = text.indexOf(sub, index + sub.length());
        }
        int[] result = new int[count];
        for (int i = 0; i < count; i++) {
            result[i] = positions[i];
        }
        return result;
    }
    public static String manualReplace(String text, String toFind, String toReplace) {
        int[] positions = findOccurrences(text, toFind);
        String result = "";
        int i = 0;
        for (int posIndex = 0; posIndex < positions.length; posIndex++) {
            int pos = positions[posIndex];
            while (i < pos) {
                result += text.charAt(i);
                i++;
            }
            result += toReplace;
            i += toFind.length();
        }
        while (i < text.length()) {
            result += text.charAt(i);
            i++;
        }
        return result;
    }
    public static boolean compareWithBuiltin(String text, String toFind, String toReplace) {
        String manual = manualReplace(text, toFind, toReplace);
        String builtin = text.replace(toFind, toReplace);
        return manual.equals(builtin);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the main text:");
        String text = sc.nextLine();
        System.out.println("Enter the substring to find:");
        String toFind = sc.nextLine();
        System.out.println("Enter the replacement substring:");
        String toReplace = sc.nextLine();
        String manualResult = manualReplace(text, toFind, toReplace);
        String builtinResult = text.replace(toFind, toReplace);
        boolean isEqual = compareWithBuiltin(text, toFind, toReplace);
        System.out.println("\nManual Replacement Result:");
        System.out.println(manualResult);
        System.out.println("\nBuilt-in Replacement Result:");
        System.out.println(builtinResult);
        System.out.println("\nDo both results match? " + isEqual);
    }
}
