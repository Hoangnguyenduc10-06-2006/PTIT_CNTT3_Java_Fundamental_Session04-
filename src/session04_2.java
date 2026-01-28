public class session04_2 {
    public static void main(String[] args) {
        String decription = "Sách giáo khoa Lớp 12, Kệ : A1-102, tình trạng mới";


        if (decription.contains("Kệ")){
            System.out.println("Trong mô tả có 'Kệ' ");
        }else {
            System.out.println("Trong mô tả không có 'Kệ' ");
        }

        int start = decription.indexOf("Kệ :") + "Kệ :".length();
        int end = decription.indexOf(",", start);


        String positionWord = decription.substring(start,end);

        String newDecription = decription.replace("Kệ", "Vị trí lưu trữ");

        System.out.println("Vị trí tìm thấy : " + positionWord);
        System.out.println("Mô tả mới : " + newDecription);

    }

}
