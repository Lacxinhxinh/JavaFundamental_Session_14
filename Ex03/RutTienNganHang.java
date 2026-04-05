package Session14.Ex01.Ex03;
import java.util.Scanner;

public class RutTienNganHang {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double soDu = 1_000_000;
        final double SO_DU_TOI_THIEU = 50_000;

        System.out.println("=== CHƯƠNG TRÌNH RÚT TIỀN ===");
        System.out.println("Số dư hiện tại: " + soDu + " đồng");

        try {
            System.out.print("Nhập số tiền muốn rút: ");
            double soTienRut = Double.parseDouble(scanner.nextLine());
            if (soTienRut <= 0) {
                System.out.println("Lỗi: Số tiền rút phải lớn hơn 0!");
            }
            else if (soTienRut > soDu) {
                System.out.println("Lỗi: Số tiền rút vượt quá số dư!");
            }
            else if ((soDu - soTienRut) < SO_DU_TOI_THIEU) {
                System.out.println("Lỗi: Tài khoản phải duy trì số dư tối thiểu 50.000 đồng!");
            }
            else {
                soDu -= soTienRut;
                System.out.println("Rút tiền thành công!");
                System.out.println("Số tiền đã rút: " + soTienRut + " đồng");
                System.out.println("Số dư còn lại: " + soDu + " đồng");
            }

        } catch (NumberFormatException e) {
            System.out.println("Lỗi: Vui lòng nhập một số hợp lệ!");
        }

        scanner.close();
    }
}