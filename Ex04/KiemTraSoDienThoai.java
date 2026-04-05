package Session14.Ex01.Ex04;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class KiemTraSoDienThoai {

    public static void validatePhoneNumber(String phone)
            throws InvalidPhoneNumberException {
        if (!phone.matches("\\d+")) {
            throw new InvalidPhoneNumberException("Chỉ được chứa chữ số!");
        }
        if (phone.length() != 10) {
            throw new InvalidPhoneNumberException("Số điện thoại phải có 10 chữ số!");
        }
        if (!phone.startsWith("0")) {
            throw new InvalidPhoneNumberException("Số điện thoại phải bắt đầu bằng 0!");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        List<String> hopLe = new ArrayList<>();
        List<String> khongHopLe = new ArrayList<>();

        System.out.println("Nhập danh sách số điện thoại (gõ 'exit' để kết thúc):");

        while (true) {
            System.out.print("Nhập: ");
            String input = scanner.nextLine();

            if (input.equalsIgnoreCase("exit")) break;

            try {
                validatePhoneNumber(input);
                hopLe.add(input);
            } catch (InvalidPhoneNumberException e) {
                khongHopLe.add(input + " (" + e.getMessage() + ")");
            }
        }
        
        System.out.println("\n--- KẾT QUẢ ---");
        System.out.println("Danh sách số điện thoại hợp lệ:");
        for (String s : hopLe) {
            System.out.println("- " + s);
        }

        System.out.println("\nDanh sách số điện thoại không hợp lệ:");
        for (String s : khongHopLe) {
            System.out.println("- " + s);
        }

        System.out.println("\nTổng kết:");
        System.out.println("Số hợp lệ: " + hopLe.size());
        System.out.println("Số không hợp lệ: " + khongHopLe.size());

        scanner.close();
    }
}