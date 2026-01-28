import java.util.regex.*;
public class session04_5 {
    public static void main(String[] args) {
        String str = "2024-05-20 | User: NguyenVanA | Action: BORROW | BookID: BK12345";
        String regex = "(\\d{4}-\\d{2}-\\d{2}) \\| User: ([A-Za-z]+) \\| Action: (BORROW) \\| BookID: (BK\\d{5})";


        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(str);

        if (matcher.matches()) {
            System.out.println("Ngày: " + matcher.group(1));
            System.out.println("User: " + matcher.group(2));
            System.out.println("Action: " + matcher.group(3));
            System.out.println("BookID: " + matcher.group(4));
        } else {
            System.out.println("Chuỗi không khớp với regex!");
        }

    }
}
