package Session14.Ex01.Ex02;


import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class XuLyDanhSachChuoi {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        List<Integer> danhSachHopLe = new ArrayList<>();
        int demKhongHopLe = 0;

        System.out.println("Nhập các chuỗi (gõ 'exit' để kết thúc):");

        while (true) {
            System.out.print("Nhập: ");
            String input = scanner.nextLine();

            if (input.equalsIgnoreCase("exit")) {
                break;
            }

            try {
                int so = Integer.parseInt(input);
                danhSachHopLe.add(so);
            } catch (NumberFormatException e) {
                demKhongHopLe++;
            }
        }

        System.out.println("\n--- KẾT QUẢ ---");
        System.out.println("Số chuỗi hợp lệ: " + danhSachHopLe.size());
        System.out.println("Số chuỗi không hợp lệ: " + demKhongHopLe);
        System.out.println("Danh sách số nguyên hợp lệ: " + danhSachHopLe);

        scanner.close();
    }
}