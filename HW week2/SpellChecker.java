import java.util.Scanner;
public class SpellChecker {
    public static String[] splitWords(String sentence) {
        int count = 0;
        for (int i = 0; i < sentence.length(); i++) {
            if (sentence.charAt(i) == ' ' || sentence.charAt(i) == '.' || sentence.charAt(i) == ',' || sentence.charAt(i) == '!') {
                count++;
            }
        }
        String[] words = new String[count + 1];
        int start = 0, index = 0;
        for (int i = 0; i <= sentence.length(); i++) {
            if (i == sentence.length() || sentence.charAt(i) == ' ' || sentence.charAt(i) == '.' || sentence.charAt(i) == ',' || sentence.charAt(i) == '!') {
                if (start < i) {
                    words[index++] = sentence.substring(start, i);
                }
                start = i + 1;
            }
        }
        String[] result = new String[index];
        for (int i = 0; i < index; i++) result[i] = words[i];
        return result;
    }
    public static int stringDistance(String w1, String w2) {
        int len1 = w1.length();
        int len2 = w2.length();
        int dist = Math.abs(len1 - len2);
        int minLen = Math.min(len1, len2);
        for (int i = 0; i < minLen; i++) {
            if (w1.charAt(i) != w2.charAt(i)) dist++;
        }
        return dist;
    }
    public static String findClosest(String word, String[] dict) {
        int minDist = Integer.MAX_VALUE;
        String suggestion = "-";
        for (int i = 0; i < dict.length; i++) {
            int d = stringDistance(word.toLowerCase(), dict[i].toLowerCase());
            if (d < minDist) {
                minDist = d;
                suggestion = dict[i];
            }
        }
        if (minDist <= 2) return suggestion;
        return "-";
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a sentence:");
        String sentence = sc.nextLine();
        System.out.println("Enter dictionary size:");
        int n = sc.nextInt();
        sc.nextLine();
        String[] dict = new String[n];
        for (int i = 0; i < n; i++) {
            dict[i] = sc.nextLine();
        }
        String[] words = splitWords(sentence);
        System.out.println("\nSpell Check Report:");
        System.out.println("Word\t\tSuggestion\tDistance\tStatus");
        for (String w : words) {
            boolean found = false;
            for (String d : dict) {
                if (w.equalsIgnoreCase(d)) {
                    found = true;
                    break;
                }
            }
            if (found) {
                System.out.println(w + "\t\t-\t\t0\t\tCorrect");
            } else {
                String suggestion = findClosest(w, dict);
                if (!suggestion.equals("-")) {
                    int dist = stringDistance(w.toLowerCase(), suggestion.toLowerCase());
                    System.out.println(w + "\t\t" + suggestion + "\t\t" + dist + "\t\tMisspelled");
                } else {
                    System.out.println(w + "\t\t-\t\t-\t\tMisspelled");
                }
            }
        }
    }
}

