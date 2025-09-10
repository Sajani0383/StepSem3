import java.util.Scanner;
public class TextCalculator {
    public static boolean validateExpression(String expr) {
        int balance = 0;
        char prev = ' ';
        for (int i = 0; i < expr.length(); i++) {
            char ch = expr.charAt(i);
            if (!((ch >= '0' && ch <= '9') || ch == '+' || ch == '-' || 
                  ch == '*' || ch == '/' || ch == '(' || ch == ')' || ch == ' ')) {
                return false;
            }
            if (ch == '(') balance++;
            if (ch == ')') balance--;
            if (balance < 0) return false;
            if ("+-*/".indexOf(ch) != -1 && "+-*/".indexOf(prev) != -1) return false;
            if (ch != ' ') prev = ch;
        }
        return balance == 0;
    }
    public static int evaluateExpression(String expr, StringBuilder steps) {
        while (expr.contains("(")) {
            int close = expr.indexOf(")");
            int open = expr.lastIndexOf("(", close);
            String inside = expr.substring(open + 1, close);
            int val = evaluateSimple(inside, steps);
            expr = expr.substring(0, open) + val + expr.substring(close + 1);
        }
        return evaluateSimple(expr, steps);
    }
    public static int evaluateSimple(String expr, StringBuilder steps) {
        expr = expr.replaceAll("\\s+", "");
        int[] numbers = new int[expr.length()];
        char[] ops = new char[expr.length()];
        int numCount = 0, opCount = 0;
        for (int i = 0; i < expr.length();) {
            char ch = expr.charAt(i);
            if (ch >= '0' && ch <= '9') {
                int j = i;
                while (j < expr.length() && expr.charAt(j) >= '0' && expr.charAt(j) <= '9') j++;
                numbers[numCount++] = Integer.parseInt(expr.substring(i, j));
                i = j;
            } else {
                ops[opCount++] = ch;
                i++;
            }
        }
        for (int i = 0; i < opCount; i++) {
            if (ops[i] == '*' || ops[i] == '/') {
                int res = (ops[i] == '*') ? numbers[i] * numbers[i+1] : numbers[i] / numbers[i+1];
                steps.append(numbers[i]).append(" ").append(ops[i]).append(" ").append(numbers[i+1]).append(" = ").append(res).append("\n");
                numbers[i] = res;
                for (int j = i+1; j < numCount-1; j++) numbers[j] = numbers[j+1];
                for (int j = i; j < opCount-1; j++) ops[j] = ops[j+1];
                numCount--; opCount--; i--;
            }
        }
        int result = numbers[0];
        for (int i = 0; i < opCount; i++) {
            if (ops[i] == '+') result += numbers[i+1];
            else if (ops[i] == '-') result -= numbers[i+1];
            steps.append("Step: ").append(result).append("\n");
        }
        return result;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of expressions:");
        int n = sc.nextInt();
        sc.nextLine();
        for (int k = 0; k < n; k++) {
            System.out.println("\nEnter expression:");
            String expr = sc.nextLine();
            if (!validateExpression(expr)) {
                System.out.println("Invalid Expression!");
                continue;
            }
            StringBuilder steps = new StringBuilder();
            int result = evaluateExpression(expr, steps);
            System.out.println("\nOriginal Expression: " + expr);
            System.out.println("Calculation Steps:\n" + steps);
            System.out.println("Final Result: " + result);
        }
    }
}
