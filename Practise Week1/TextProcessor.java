import java.util.*;
public class TextProcessor {
    public static String cleanInput(String input) {
        input = input.trim().replaceAll("\\s+", " "); 
        String[] words = input.split(" ");
        StringBuilder sb = new StringBuilder();
        for (String w : words) {
            if (w.length() > 0) {
                sb.append(Character.toUpperCase(w.charAt(0)))
                  .append(w.substring(1).toLowerCase())
                  .append(" ");
            }
        }
        return sb.toString().trim();
    }
    public static void analyzeText(String text) {
        int charCount = text.replace(" ", "").length();
        int sentenceCount = text.split("[.!?]").length;
        String[] words = text.split("\\s+");
        int wordCount = words.length;
        String longestWord = "";
        for (String w : words) {
            String clean = w.replaceAll("[^a-zA-Z]", "");
            if (clean.length() > longestWord.length()) longestWord = clean;
        }
        Map<Character, Integer> freq = new HashMap<>();
        for (char c : text.toLowerCase().toCharArray()) {
            if (Character.isLetter(c)) {
                freq.put(c, freq.getOrDefault(c, 0) + 1);
            }
        }
        char mostCommon = ' ';
        int maxFreq = 0;
        for (char c : freq.keySet()) {
            if (freq.get(c) > maxFreq) {
                maxFreq = freq.get(c);
                mostCommon = c;
            }
        }
        System.out.println("\n=== TEXT ANALYSIS ===");
        System.out.printf("%-20s : %d%n", "Word Count", wordCount);
        System.out.printf("%-20s : %d%n", "Sentence Count", sentenceCount);
        System.out.printf("%-20s : %d%n", "Character Count", charCount);
        System.out.printf("%-20s : %s%n", "Longest Word", longestWord);
        System.out.printf("%-20s : %c (%d times)%n", "Most Common Char", mostCommon, maxFreq);
    }
    public static String[] getWordsSorted(String text) {
        String[] words = text.replaceAll("[^a-zA-Z ]", "").toLowerCase().split("\\s+");
        Arrays.sort(words);
        return words;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== TEXT PROCESSOR ===");
        System.out.print("Enter a paragraph: ");
        String input = scanner.nextLine();
        String cleaned = cleanInput(input);
        System.out.println("\nCleaned Input: " + cleaned);
        analyzeText(cleaned);
        String[] sortedWords = getWordsSorted(cleaned);
        System.out.println("\n=== SORTED WORDS ===");
        for (String w : sortedWords) {
            System.out.println(w);
        }
        System.out.print("\nEnter a word to search: ");
        String search = scanner.nextLine().toLowerCase();
        boolean found = Arrays.asList(sortedWords).contains(search);
        System.out.printf("Search Result: \"%s\" %s in the text.%n",
                search, found ? "found" : "not found");

        scanner.close();
    }
}
