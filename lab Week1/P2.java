import java.util.Scanner;
public class P2 {
    public static int findLength(String s) {
        int count = 0;
        try {
            while (true) {
                s.charAt(count);
                count++;
            }
        } catch (StringIndexOutOfBoundsException e) {
        }
        return count;
    }
    public static String[] splitWords(String text) {
        text = text + " ";
        int n = findLength(text);
        String[] temp = new String[n];
        int wordCount = 0;
        String word = "";
        for (int i = 0; i < n; i++) {
            char c = text.charAt(i);
            if (c != ' ') {
                word += c;
            } else {
                if (findLength(word) > 0) {
                    temp[wordCount] = word;
                    wordCount++;
                    word = "";
                }
            }
        }
        String[] words = new String[wordCount];
        for (int i = 0; i < wordCount; i++) {
            words[i] = temp[i];
        }
        return words;
    }
    public static String[][] wordWithLength(String[] words) {
        String[][] result = new String[words.length][2];
        for (int i = 0; i < words.length; i++) {
            result[i][0] = words[i];
            result[i][1] = String.valueOf(findLength(words[i]));
        }
        return result;
    }
    public static int[] findShortestLongest(String[][] arr) {
        int minLen = Integer.parseInt(arr[0][1]);
        int maxLen = Integer.parseInt(arr[0][1]);
        int minIndex = 0, maxIndex = 0;
        for (int i = 1; i < arr.length; i++) {
            int len = Integer.parseInt(arr[i][1]);
            if (len < minLen) {
                minLen = len;
                minIndex = i;
            }
            if (len > maxLen) {
                maxLen = len;
                maxIndex = i;
            }
        }
        return new int[]{minIndex, maxIndex};
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
		System.out.print("Enter a string: ");
        String text = sc.nextLine();
        String[] words = splitWords(text);
        String[][] wordLen = wordWithLength(words);
        int[] result = findShortestLongest(wordLen);
        System.out.println("Shortest: " + wordLen[result[0]][0]);
        System.out.println("Longest: " + wordLen[result[1]][0]);
    }
}

