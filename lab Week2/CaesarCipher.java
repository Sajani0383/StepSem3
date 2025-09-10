import java.util.Scanner;
public class CaesarCipher {
    public static String encrypt(String text, int shift) {
        String result = "";
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch >= 'A' && ch <= 'Z') {
                result += (char)('A' + (ch - 'A' + shift) % 26);
            } else if (ch >= 'a' && ch <= 'z') {
                result += (char)('a' + (ch - 'a' + shift) % 26);
            } else {
                result += ch;
            }
        }
        return result;
    }
    public static String decrypt(String text, int shift) {
        String result = "";
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch >= 'A' && ch <= 'Z') {
                result += (char)('A' + (ch - 'A' - shift + 26) % 26);
            } else if (ch >= 'a' && ch <= 'z') {
                result += (char)('a' + (ch - 'a' - shift + 26) % 26);
            } else {
                result += ch;
            }
        }
        return result;
    }
    public static void displayASCII(String text) {
        for (int i = 0; i < text.length(); i++) {
            System.out.print(text.charAt(i) + "(" + (int)text.charAt(i) + ") ");
        }
        System.out.println();
    }
    public static boolean validate(String original, String decrypted) {
        return original.equals(decrypted);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter text to encrypt:");
        String text = sc.nextLine();
        System.out.println("Enter shift value:");
        int shift = sc.nextInt();
        System.out.println("\nOriginal Text with ASCII:");
        displayASCII(text);
        String encrypted = encrypt(text, shift);
        System.out.println("\nEncrypted Text with ASCII:");
        displayASCII(encrypted);
        String decrypted = decrypt(encrypted, shift);
        System.out.println("\nDecrypted Text with ASCII:");
        displayASCII(decrypted);
        System.out.println("\nDecryption matches original? " + validate(text, decrypted));
    }
}
