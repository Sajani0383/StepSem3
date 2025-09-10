import java.util.*;
public class CharFrequency {
    public static String[][] getFrequencies(String s) {
        int[] freq = new int[256];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i)]++;
        }
        String[][] result = new String[s.length()][2];
        int index = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (freq[c] > 0) {
                result[index][0] = String.valueOf(c);
                result[index][1] = String.valueOf(freq[c]);
                freq[c] = 0; 
                index++;
            }
        }
        String[][] finalResult = new String[index][2];
        for (int i = 0; i < index; i++) finalResult[i] = result[i];
        return finalResult;
    }
    public static void display(String[][] arr) {
        System.out.printf("\nCharacter   Frequency\n");
        System.out.printf("---------------------\n");
        for (int i = 0; i < arr.length; i++) {
            System.out.printf("   %s\t\t   %s\n", arr[i][0], arr[i][1]);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.printf("Enter a string: ");
        String s = sc.nextLine();
        String[][] freq = getFrequencies(s);
        display(freq);
        sc.close();
    }
}
