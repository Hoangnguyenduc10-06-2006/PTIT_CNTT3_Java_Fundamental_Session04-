import java.util.Scanner;

public class session04_1 {
    public static void main(String[] args) {
        String author = "nguyễn văn a";
        String title = "lập TRÌNH java Cơ bản";

        StringBuilder result = new StringBuilder();
        author = author.trim();
        title = title.toUpperCase();
        String[] authorName = author.split("\\s+");
        for (String word : authorName) {
            String formatted = word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase();
            result.append(formatted).append(" ");
        }

        String output = result.toString().trim();

        System.out.println("[" + title + "]" + " - " + output);
    }
}