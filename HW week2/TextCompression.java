import java.util.Scanner;
public class TextCompression {
    public static char[] uniqueChars(String text) {
        StringBuilder unique = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (unique.indexOf(String.valueOf(ch)) == -1) {
                unique.append(ch);
            }
        }
        char[] arr = new char[unique.length()];
        for (int i = 0; i < unique.length(); i++) {
            arr[i] = unique.charAt(i);
        }
        return arr;
    }
    public static int[] charFrequencies(String text, char[] chars) {
        int[] freq = new int[chars.length];
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            for (int j = 0; j < chars.length; j++) {
                if (ch == chars[j]) {
                    freq[j]++;
                    break;
                }
            }
        }
        return freq;
    }
    public static String[][] createCodes(char[] chars, int[] freq) {
        String[][] mapping = new String[chars.length][2];
        String symbols = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz!@#$%^&*";
        int index = 0;
        for (int i = 0; i < chars.length; i++) {
            int max = -1, pos = -1;
            for (int j = 0; j < chars.length; j++) {
                if (freq[j] > max) {
                    max = freq[j];
                    pos = j;
                }
            }
            mapping[i][0] = String.valueOf(chars[pos]);
            mapping[i][1] = String.valueOf(symbols.charAt(index++));
            freq[pos] = -1;
        }
        return mapping;
    }
    public static String compressText(String text, String[][] mapping) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            String ch = String.valueOf(text.charAt(i));
            for (int j = 0; j < mapping.length; j++) {
                if (mapping[j][0].equals(ch)) {
                    sb.append(mapping[j][1]);
                    break;
                }
            }
        }
        return sb.toString();
    }
    public static String decompressText(String compressed, String[][] mapping) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < compressed.length(); i++) {
            String code = String.valueOf(compressed.charAt(i));
            for (int j = 0; j < mapping.length; j++) {
                if (mapping[j][1].equals(code)) {
                    sb.append(mapping[j][0]);
                    break;
                }
            }
        }
        return sb.toString();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter text to compress:");
        String text = sc.nextLine();
        char[] chars = uniqueChars(text);
        int[] freq = charFrequencies(text, chars);
        String[][] mapping = createCodes(chars, freq.clone());
        String compressed = compressText(text, mapping);
        String decompressed = decompressText(compressed, mapping);
        System.out.println("\nCharacter Frequency Table:");
        for (int i = 0; i < chars.length; i++) {
            System.out.println(chars[i] + " -> " + freq[i]);
        }
        System.out.println("\nCompression Mapping:");
        for (int i = 0; i < mapping.length; i++) {
            System.out.println(mapping[i][0] + " -> " + mapping[i][1]);
        }
        System.out.println("\nOriginal Text: " + text);
        System.out.println("Compressed Text: " + compressed);
        System.out.println("Decompressed Text: " + decompressed);
        double ratio = ((double) compressed.length() / text.length()) * 100;
        System.out.printf("\nCompression Efficiency: %.2f%%\n", (100 - ratio));
    }
}
