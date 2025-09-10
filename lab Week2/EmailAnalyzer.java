import java.util.Scanner;
public class EmailAnalyzer {
    public static boolean isValidEmail(String email) {
        int atPos = email.indexOf('@');
        int lastAt = email.lastIndexOf('@');
        if (atPos == -1 || atPos != lastAt) return false;
        int dotPos = email.indexOf('.', atPos);
        if (dotPos == -1) return false;
        if (atPos == 0 || atPos == email.length() - 1) return false;
        if (dotPos == atPos + 1 || dotPos == email.length() - 1) return false;
        return true;
    }
    public static String[] extractParts(String email) {
        int atPos = email.indexOf('@');
        String username = email.substring(0, atPos);
        String domain = email.substring(atPos + 1);
        int dotPos = domain.lastIndexOf('.');
        String domainName = domain.substring(0, dotPos);
        String extension = domain.substring(dotPos + 1);
        return new String[]{username, domain, domainName, extension};
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of emails:");
        int n = sc.nextInt();
        sc.nextLine();
        String[] emails = new String[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Enter email " + (i + 1) + ":");
            emails[i] = sc.nextLine();
        }
        int validCount = 0, invalidCount = 0, totalUsernameLength = 0;
        String[] domains = new String[n];
        int domainIndex = 0;
        System.out.println("\nEmail Analysis:");
        System.out.println("Email\t\t\tUsername\tDomain\t\tDomainName\tExtension\tValid?");
        for (String email : emails) {
            if (isValidEmail(email)) {
                validCount++;
                String[] parts = extractParts(email);
                totalUsernameLength += parts[0].length();
                domains[domainIndex++] = parts[1];
                System.out.println(email + "\t" + parts[0] + "\t\t" + parts[1] + "\t" +
                                   parts[2] + "\t\t" + parts[3] + "\t\tValid");
            } else {
                invalidCount++;
                System.out.println(email + "\t-\t\t-\t\t-\t\t-\t\tInvalid");
            }
        }
        String mostCommonDomain = "-";
        int maxCount = 0;
        for (int i = 0; i < domainIndex; i++) {
            int count = 0;
            for (int j = 0; j < domainIndex; j++) {
                if (domains[i].equals(domains[j])) count++;
            }
            if (count > maxCount) {
                maxCount = count;
                mostCommonDomain = domains[i];
            }
        }
        double avgUsernameLength = validCount > 0 ? (double) totalUsernameLength / validCount : 0;
        System.out.println("\nStatistics:");
        System.out.println("Total Valid Emails: " + validCount);
        System.out.println("Total Invalid Emails: " + invalidCount);
        System.out.println("Most Common Domain: " + mostCommonDomain);
        System.out.println("Average Username Length: " + avgUsernameLength);
    }
}
