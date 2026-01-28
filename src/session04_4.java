import java.util.regex.Matcher;
import java.util.regex.Pattern;
public class session04_4 {
    public static void main(String[] args) {
        String checkCard = "^[A-Z]{2}(\\d{4})(\\d{5})$";
        String cardId = "TV202312345";
        Pattern pattern = Pattern.compile(checkCard);
        Matcher matcher = pattern.matcher(cardId);

        if (cardId.matches(checkCard)){
            System.out.println("Mã thẻ hợp lệ");
        }else {
            if (!cardId.matches("^TV.*")){
                System.out.println("Mã thể thiếu tiền tố TV");
            } else if (!cardId.matches("^TV(\\d{4}).*$")) {
                System.out.println("Năm không hợp lệ");
            }else if (!cardId.matches("^TV(\\d{4})(\\d{5})$")){
                System.out.println("5 số ngẫu nhiên của bạn chưa đủ");
            }
        }
    }
}
