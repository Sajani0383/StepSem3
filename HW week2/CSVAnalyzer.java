import java.util.Scanner;
public class CSVAnalyzer {
    public static String[][] parseCSV(String input) {
        int rows = 1;
        for (int i = 0; i < input.length(); i++) {
            if (input.charAt(i) == '\n') rows++;
        }
        String[][] data = new String[rows][];
        int row = 0, start = 0;
        for (int i = 0; i < input.length(); i++) {
            if (input.charAt(i) == '\n') {
                data[row++] = parseLine(input.substring(start, i));
                start = i + 1;
            }
        }
        if (start < input.length()) data[row++] = parseLine(input.substring(start));
        return data;
    }
    public static String[] parseLine(String line) {
        int fields = 1;
        for (int i = 0; i < line.length(); i++) {
            if (line.charAt(i) == ',') fields++;
        }
        String[] arr = new String[fields];
        int col = 0, start = 0;
        for (int i = 0; i < line.length(); i++) {
            if (line.charAt(i) == ',') {
                arr[col++] = line.substring(start, i).trim();
                start = i + 1;
            }
        }
        arr[col] = line.substring(start).trim();
        return arr;
    }
    public static void analyzeData(String[][] data) {
        if (data.length <= 1) {
            System.out.println("No records to analyze.");
            return;
        }
        int cols = data[0].length;
        int records = data.length - 1;
        System.out.println("\nFormatted Table:");
        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.printf("%-15s", data[i][j]);
            }
            System.out.println();
        }
        System.out.println("\nData Summary Report:");
        System.out.println("Total records: " + records);
        for (int j = 0; j < cols; j++) {
            boolean numeric = true;
            double min = Double.MAX_VALUE, max = Double.MIN_VALUE, sum = 0;
            int count = 0;
            for (int i = 1; i < data.length; i++) {
                String val = data[i][j];
                if (val.isEmpty()) {
                    numeric = false;
                    break;
                }
                try {
                    double num = Double.parseDouble(val);
                    if (num < min) min = num;
                    if (num > max) max = num;
                    sum += num;
                    count++;
                } catch (NumberFormatException e) {
                    numeric = false;
                    break;
                }
            }
            if (numeric && count > 0) {
                System.out.printf("Column: %s | Min: %.2f | Max: %.2f | Avg: %.2f%n",
                        data[0][j], min, max, (sum / count));
            } else {
                System.out.printf("Column: %s | Non-numeric or insufficient data%n", data[0][j]);
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter CSV-like data (end with an empty line):");
        StringBuilder sb = new StringBuilder();
        while (true) {
            String line = sc.nextLine();
            if (line.isEmpty()) break;
            sb.append(line).append("\n");
        }
        String input = sb.toString().trim();
        if (input.isEmpty()) {
            System.out.println("No data entered.");
            return;
        }
        String[][] data = parseCSV(input);
        analyzeData(data);
    }
}
