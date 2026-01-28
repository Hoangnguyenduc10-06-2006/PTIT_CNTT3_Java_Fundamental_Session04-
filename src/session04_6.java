import java.util.*;
import java.util.regex.*;
public class session04_6 {
    public static void checkBadWord(String review,String[] blackList){
        for (String badWord : blackList){
            String regex = ("(?i)\\b") + badWord;
            Pattern pattern = Pattern.compile(regex);
            Matcher matcher = pattern.matcher(review);

            StringBuilder sb = new StringBuilder();
            while (matcher.find()) {
                String stars = "*".repeat(badWord.length());
                matcher.appendReplacement(sb, stars);
            }
            matcher.appendTail(sb);
            review = sb.toString();
        }

        if (review.length() > 200) {
            int cutIndex = 200;
            while (cutIndex < review.length() && review.charAt(cutIndex) != ' ') {
                cutIndex++;
            }
            StringBuilder sb = new StringBuilder(review.substring(0, cutIndex));
            sb.append("...");
            review = sb.toString();
        }

        System.out.println(review);
    }
    public static void main(String[] args) {
        String[] blackList = {"tệ","ngu ngốc và không đáng đọc","wibu"};
        String review1 =  "Cuốn sách này đọc rất tệ, chỉ wibu mới đọc";
        String review2 =  "Tạo một danh sách \"Blacklist\" các từ nhạy cảm\n" +
                "Sử dụng Regex để tìm tất cả các từ trong Blacklist (không phân biệt hoa thường) trong đoạn đánh giá\n" +
                "Thay thế các từ nhạy cảm đó bằng ký tự hình sao (****) dựa trên độ dài của từ đó\n" +
                "Nếu đoạn đánh giá quá dài (trên 200 ký tự), hãy sử dụng substring và StringBuilder để cắt ngắn và thêm dấu ba chấm \"...\" ở cuối, nhưng phải đảm bảo không cắt ngang giữa một từ";

        System.out.println("Đánh giá sau xử lý:");
        checkBadWord(review1,blackList);
        checkBadWord(review2,blackList);

    }
}
