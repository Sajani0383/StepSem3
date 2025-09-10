import java.util.Scanner;
public class TextFormatter {
    public static String[] splitWords(String text) {
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == ' ') count++;
        }
        String[] words = new String[count + 1];
        int start = 0, index = 0;
        for (int i = 0; i <= text.length(); i++) {
            if (i == text.length() || text.charAt(i) == ' ') {
                words[index++] = text.substring(start, i);
                start = i + 1;
            }
        }
        return words;
    }
    public static String justifyText(String[] words, int width) {
        StringBuilder result = new StringBuilder();
        int i = 0;
        while (i < words.length) {
            int lineLen = words[i].length();
            int j = i + 1;
            while (j < words.length && lineLen + 1 + words[j].length() <= width) {
                lineLen += 1 + words[j].length();
                j++;
            }
            int gaps = j - i - 1;
            StringBuilder line = new StringBuilder();
            if (j == words.length || gaps == 0) {
                for (int k = i; k < j; k++) {
                    line.append(words[k]);
                    if (k < j - 1) line.append(" ");
                }
                while (line.length() < width) line.append(" ");
            } else {
                int totalSpaces = width - (lineLen - gaps);
                int spaceEach = totalSpaces / gaps;
                int extra = totalSpaces % gaps;
                for (int k = i; k < j; k++) {
                    line.append(words[k]);
                    if (k < j - 1) {
                        for (int s = 0; s < spaceEach; s++) line.append(" ");
                        if (extra > 0) {
                            line.append(" ");
                            extra--;
                        }
                    }
                }
            }
            result.append(line.toString()).append("\n");
            i = j;
        }
        return result.toString();
    }
    public static String centerAlign(String[] words, int width) {
        StringBuilder result = new StringBuilder();
        StringBuilder line = new StringBuilder();
        for (int i = 0; i < words.length; i++) {
            if (line.length() + words[i].length() + 1 > width) {
                int padding = (width - line.length()) / 2;
                StringBuilder centered = new StringBuilder();
                for (int p = 0; p < padding; p++) centered.append(" ");
                centered.append(line.toString());
                result.append(centered).append("\n");
                line = new StringBuilder();
            }
            if (line.length() > 0) line.append(" ");
            line.append(words[i]);
        }
        if (line.length() > 0) {
            int padding = (width - line.length()) / 2;
            StringBuilder centered = new StringBuilder();
            for (int p = 0; p < padding; p++) centered.append(" ");
            centered.append(line.toString());
            result.append(centered).append("\n");
        }
        return result.toString();
    }
    public static void performanceComparison(String text, int width) {
        String[] words = splitWords(text);
        long start1 = System.nanoTime();
        String justify1 = justifyText(words, width);
        long end1 = System.nanoTime();
        long start2 = System.nanoTime();
        String result = "";
        int i = 0;
        while (i < words.length) {
            String line = "";
            while (i < words.length && line.length() + words[i].length() + 1 <= width) {
                if (line.length() > 0) line += " ";
                line += words[i];
                i++;
            }
            result += line + "\n";
        }
        long end2 = System.nanoTime();
        System.out.println("\nPerformance Analysis:");
        System.out.println("Using StringBuilder: " + (end1 - start1) + " ns");
        System.out.println("Using String Concatenation: " + (end2 - start2) + " ns");
    }
    public static void displayFormatted(String text, int width) {
        String[] words = splitWords(text);
        System.out.println("\nOriginal Text:");
        System.out.println(text);
        System.out.println("\nLeft-Justified Text:");
        String justified = justifyText(words, width);
        String[] lines = justified.split("\n");
        for (int i = 0; i < lines.length; i++) {
            System.out.println((i + 1) + ": " + lines[i] + " (" + lines[i].length() + ")");
        }
        System.out.println("\nCenter-Aligned Text:");
        String centered = centerAlign(words, width);
        String[] lines2 = centered.split("\n");
        for (int i = 0; i < lines2.length; i++) {
            System.out.println((i + 1) + ": " + lines2[i] + " (" + lines2[i].length() + ")");
        }
        performanceComparison(text, width);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter text to format:");
        String text = sc.nextLine();
        System.out.println("Enter desired width:");
        int width = sc.nextInt();
        displayFormatted(text, width);
    }
}
