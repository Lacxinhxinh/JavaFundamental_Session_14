package Session14.Ex01;

import java.util.Scanner;

public class KiemTraSoNguyenTo {
    public static boolean laSoNguyenTo(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Nhập một số nguyên: ");
            int n = scanner.nextInt();

            if (n <= 0) {
                System.out.println("Lỗi: Số nhập vào không hợp lệ (phải > 0 để kiểm tra số nguyên tố).");
            } else {
                if (laSoNguyenTo(n)) {
                    System.out.println(n + " là số nguyên tố.");
                } else {
                    System.out.println(n + " không phải là số nguyên tố.");
                }
            }

        } catch (Exception e) {
            System.out.println("Lỗi: Bạn phải nhập một số nguyên hợp lệ!");
        }
        scanner.close();
    }
}