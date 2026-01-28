import java.text.SimpleDateFormat;
import java.util.Date;
public class session04_3 {
    public static void main(String[] args) {
        String[] transactions = {"BK001-20/01","BK002-21/01","BK003-22/01"};
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");

        String timeStamp = sdf.format(new Date());


        long start1 = System.currentTimeMillis();
        String str = "";
        for (int i = 0; i < transactions.length; i++) {
            str += "GiaoDich :" + transactions[i] + "\n";
        }
        long end1 = System.currentTimeMillis();
        System.out.println("Thời gian dùng + : " + (end1 - start1) + " ms");


        long start2 = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < transactions.length; i++) {
            sb.append("GiaoDich :").append(transactions[i]).append("\n");
        }
        long end2 = System.currentTimeMillis();

        System.out.println("Ngày tạo : " + timeStamp);
        System.out.println(sb);
        System.out.println("Thời gian dùng + : " + (end1 - start1) + " ms");
        System.out.println("Thời gian dùng StringBuilder: " + (end2 - start2) + " ms");


    }
}
