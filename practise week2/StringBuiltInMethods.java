public class StringBuiltInMethods {
    public static void main(String[] args) {
        String sampleText = " Java Programming is Fun and Challenging! ";
        System.out.println("Original: \""+sampleText+"\"");
        System.out.println("Length with spaces: "+sampleText.length());
        String trimmed=sampleText.trim();
        System.out.println("Trimmed: \""+trimmed+"\"");
        System.out.println("Length after trim: "+trimmed.length());
        System.out.println("Character at index 5: "+sampleText.charAt(5));
        System.out.println("Substring 'Programming': "+trimmed.substring(5,16));
        System.out.println("Index of 'Fun': "+trimmed.indexOf("Fun"));
        System.out.println("Contains 'Java': "+trimmed.contains("Java"));
        System.out.println("Starts with 'Java': "+trimmed.startsWith("Java"));
        System.out.println("Ends with '!': "+trimmed.endsWith("!"));
        System.out.println("Uppercase: "+trimmed.toUpperCase());
        System.out.println("Lowercase: "+trimmed.toLowerCase());
        System.out.println("Vowel count: "+countVowels(trimmed));
        System.out.print("Occurrences of 'a': ");
        findAllOccurrences(trimmed,'a');
    }
    public static int countVowels(String text){
        int count=0;
        text=text.toLowerCase();
        for(int i=0;i<text.length();i++){
            char c=text.charAt(i);
            if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u'){
                count++;
            }
        }
        return count;
    }
    public static void findAllOccurrences(String text,char target){
        for(int i=0;i<text.length();i++){
            if(text.charAt(i)==target){
                System.out.print(i+" ");
            }
        }
        System.out.println();
    }
}
