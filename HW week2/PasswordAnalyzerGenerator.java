import java.util.Scanner;
import java.util.Random;
public class PasswordAnalyzerGenerator {
    public static int[] analyzePassword(String password) {
        int upper = 0, lower = 0, digit = 0, special = 0;
        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);
            int ascii = (int) ch;
            if (ascii >= 65 && ascii <= 90) upper++;
            else if (ascii >= 97 && ascii <= 122) lower++;
            else if (ascii >= 48 && ascii <= 57) digit++;
            else if (ascii >= 33 && ascii <= 126) special++;
        }
        return new int[]{upper, lower, digit, special};
    }
    public static int calculateScore(String password, int[] counts) {
        int score = 0;
        if (password.length() > 8) {
            score += (password.length() - 8) * 2;
        }
        if (counts[0] > 0) score += 10;
        if (counts[1] > 0) score += 10;
        if (counts[2] > 0) score += 10;
        if (counts[3] > 0) score += 10;
        String lowerPass = password.toLowerCase();
        if (lowerPass.contains("123") || lowerPass.contains("abc") || lowerPass.contains("qwerty")) {
            score -= 10;
        }
        return score;
    }
    public static String getStrength(int score) {
        if (score <= 20) return "Weak";
        else if (score <= 50) return "Medium";
        else return "Strong";
    }
    public static String generatePassword(int length) {
        Random rand = new Random();
        StringBuilder sb = new StringBuilder();
        sb.append((char) (65 + rand.nextInt(26)));
        sb.append((char) (97 + rand.nextInt(26)));
        sb.append((char) (48 + rand.nextInt(10)));
        sb.append((char) (33 + rand.nextInt(15)));
        String allChars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*()_-+=<>?";
        for (int i = sb.length(); i < length; i++) {
            sb.append(allChars.charAt(rand.nextInt(allChars.length())));
        }
        char[] arr = sb.toString().toCharArray();
        for (int i = 0; i < arr.length; i++) {
            int j = rand.nextInt(arr.length);
            char temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
        return new String(arr);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of passwords to analyze:");
        int n = sc.nextInt();
        sc.nextLine();
        String[] passwords = new String[n];
        for (int i = 0; i < n; i++) {
            passwords[i] = sc.nextLine();
        }
        System.out.println("\nPassword Analysis Report:");
        System.out.printf("%-15s %-8s %-10s %-10s %-10s %-12s %-8s %-10s\n",
                "Password", "Length", "Upper", "Lower", "Digits", "SpecialChars", "Score", "Strength");
        for (String pass : passwords) {
            int[] counts = analyzePassword(pass);
            int score = calculateScore(pass, counts);
            String strength = getStrength(score);
            System.out.printf("%-15s %-8d %-10d %-10d %-10d %-12d %-8d %-10s\n",
                    pass, pass.length(), counts[0], counts[1], counts[2], counts[3], score, strength);
        }
        System.out.println("\nGenerate a strong password:");
        System.out.println("Enter desired length:");
        int len = sc.nextInt();
        String newPass = generatePassword(len);
        System.out.println("Generated Strong Password: " + newPass);
    }
}
