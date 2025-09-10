import java.util.*;
public class AdvancedStringAnalyzer {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== ADVANCED STRING ANALYZER ===");
        System.out.print("Enter first string: ");
        String str1 = scanner.nextLine();
        System.out.print("Enter second string: ");
        String str2 = scanner.nextLine();
        performAllComparisons(str1,str2);
        analyzeMemoryUsage(str1,str2);
        demonstrateStringIntern();
        String[] arr={str1,str2};
        System.out.println("Optimized String Processing: "+optimizedStringProcessing(arr));
        scanner.close();
    }
    public static double calculateSimilarity(String str1,String str2){
        int m=str1.length(),n=str2.length();
        int[][] dp=new int[m+1][n+1];
        for(int i=0;i<=m;i++)dp[i][0]=i;
        for(int j=0;j<=n;j++)dp[0][j]=j;
        for(int i=1;i<=m;i++){
            for(int j=1;j<=n;j++){
                int cost=(str1.charAt(i-1)==str2.charAt(j-1))?0:1;
                dp[i][j]=Math.min(Math.min(dp[i-1][j]+1,dp[i][j-1]+1),dp[i-1][j-1]+cost);
            }
        }
        int dist=dp[m][n];
        int maxLen=Math.max(m,n);
        return maxLen==0?100:((1-(double)dist/maxLen)*100);
    }
    public static void performAllComparisons(String str1,String str2){
        System.out.println("Reference Equality (==): "+(str1==str2));
        System.out.println("Content Equality (equals): "+str1.equals(str2));
        System.out.println("Case-Insensitive Equality: "+str1.equalsIgnoreCase(str2));
        System.out.println("Lexicographic Comparison: "+str1.compareTo(str2));
        System.out.println("Case-Insensitive Lexicographic Comparison: "+str1.compareToIgnoreCase(str2));
        System.out.printf("Similarity Percentage: %.2f%%\n",calculateSimilarity(str1,str2));
    }
    public static void analyzeMemoryUsage(String... strings){
        for(String s:strings){
            System.out.println("Approx memory for \""+s+"\": "+(40+s.length()*2)+" bytes");
        }
    }
    public static String optimizedStringProcessing(String[] inputs){
        StringBuilder sb=new StringBuilder();
        for(String s:inputs)sb.append(s).append(" ");
        return sb.toString().trim();
    }
    public static void demonstrateStringIntern(){
        String a=new String("hello");
        String b="hello";
        System.out.println("Before intern: "+(a==b));
        a=a.intern();
        System.out.println("After intern: "+(a==b));
    }
}
