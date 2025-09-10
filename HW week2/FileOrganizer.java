import java.util.*;
public class FileOrganizer {
    static class FileInfo {
        String original;
        String name;
        String extension;
        String category;
        String newName;
        FileInfo(String original, String name, String extension) {
            this.original = original;
            this.name = name;
            this.extension = extension;
        }
    }
    public static FileInfo extractFileInfo(String filename) {
        int dot = filename.lastIndexOf(".");
        if (dot == -1 || dot == filename.length() - 1) {
            return new FileInfo(filename, filename, "");
        }
        String name = filename.substring(0, dot);
        String ext = filename.substring(dot + 1);
        return new FileInfo(filename, name, ext.toLowerCase());
    }
    public static String categorize(String ext) {
        if (ext.equals("txt") || ext.equals("doc") || ext.equals("docx") || ext.equals("pdf"))
            return "Document";
        else if (ext.equals("jpg") || ext.equals("jpeg") || ext.equals("png") || ext.equals("gif"))
            return "Image";
        else if (ext.equals("mp3") || ext.equals("wav"))
            return "Audio";
        else if (ext.equals("mp4") || ext.equals("mkv") || ext.equals("avi"))
            return "Video";
        else if (ext.isEmpty())
            return "Unknown";
        else
            return "Other";
    }
    public static String generateNewName(String category, String ext, int counter) {
        StringBuilder sb = new StringBuilder();
        sb.append(category.substring(0, 3).toUpperCase());
        sb.append("_");
        sb.append(counter);
        if (!ext.isEmpty()) {
            sb.append(".").append(ext);
        }
        return sb.toString();
    }
    public static void displayReport(List<FileInfo> files) {
        System.out.printf("%-20s %-12s %-20s%n", "Original Name", "Category", "New Name");
        System.out.println("---------------------------------------------------------");
        Map<String, Integer> categoryCounts = new HashMap<>();
        for (FileInfo f : files) {
            System.out.printf("%-20s %-12s %-20s%n", f.original, f.category, f.newName);
            categoryCounts.put(f.category, categoryCounts.getOrDefault(f.category, 0) + 1);
        }
        System.out.println("\nCategory Counts:");
        for (Map.Entry<String, Integer> e : categoryCounts.entrySet()) {
            System.out.println(e.getKey() + ": " + e.getValue());
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of files: ");
        int n = Integer.parseInt(sc.nextLine());
        List<FileInfo> files = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            System.out.print("Enter file name: ");
            String fname = sc.nextLine();
            FileInfo fi = extractFileInfo(fname);
            fi.category = categorize(fi.extension);
            files.add(fi);
        }
        Map<String, Integer> counters = new HashMap<>();
        for (FileInfo f : files) {
            int count = counters.getOrDefault(f.category, 0) + 1;
            counters.put(f.category, count);
            f.newName = generateNewName(f.category, f.extension, count);
        }
        displayReport(files);
    }
}
