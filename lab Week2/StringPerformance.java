import java.util.Scanner;
public class StringPerformance {
    public static long[] testStringConcat(int n) {
        long start = System.currentTimeMillis();
        String str = "";
        for (int i = 0; i < n; i++) {
            str += "a";
        }
        long end = System.currentTimeMillis();
        return new long[]{end - start, str.length()};
    }
    public static long[] testStringBuilder(int n) {
        long start = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append("a");
        }
        long end = System.currentTimeMillis();
        return new long[]{end - start, sb.length()};
    }
    public static long[] testStringBuffer(int n) {
        long start = System.currentTimeMillis();
        StringBuffer sbf = new StringBuffer();
        for (int i = 0; i < n; i++) {
            sbf.append("a");
        }
        long end = System.currentTimeMillis();
        return new long[]{end - start, sbf.length()};
    }
    public static void displayComparison(long[] concat, long[] builder, long[] buffer) {
        System.out.println("\nMethod\t\tTime(ms)\tLength");
        System.out.println("String\t\t" + concat[0] + "\t\t" + concat[1]);
        System.out.println("StringBuilder\t" + builder[0] + "\t\t" + builder[1]);
        System.out.println("StringBuffer\t" + buffer[0] + "\t\t" + buffer[1]);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of iterations:");
        int n = sc.nextInt();
        long[] concatResult = testStringConcat(n);
        long[] builderResult = testStringBuilder(n);
        long[] bufferResult = testStringBuffer(n);
        displayComparison(concatResult, builderResult, bufferResult);
    }
}
