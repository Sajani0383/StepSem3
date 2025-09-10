import java.util.*;
public class CharFrequencyNested {
    public static String[] getFrequencies(String s) {
        char[] chars = s.toCharArray();
        int[] freq = new int[chars.length];
        for (int i = 0; i < chars.length; i++) {
            freq[i] = 1;
            for (int j = i + 1; j < chars.length; j++) {
                if (chars[i] == chars[j] && chars[i] != '0') {
                    freq[i]++;
                    chars[j] = '0'; 
                }
            }
        }
        String[] result = new String[chars.length];
        int index = 0;
        for (int i = 0; i < chars.length; i++) {
            if (chars[i] != '0') {
                result[index++] = chars[i] + " -> " + freq[i];
            }
        }
        return Arrays.copyOf(result, index);
    }
    public static void display(String[] arr) {
        System.out.printf("\nCharacter   Frequency\n");
        System.out.printf("---------------------\n");
        for (String s : arr) {
            String[] parts = s.split(" -> ");
            System.out.printf("   %s\t\t   %s\n", parts[0], parts[1]);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.printf("Enter a string: ");
        String s = sc.nextLine();

        String[] freq = getFrequencies(s);
        display(freq);

        sc.close();
    }
}
