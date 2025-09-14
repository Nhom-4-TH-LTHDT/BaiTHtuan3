
import java.util.Scanner;

public class Bai4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập số tiền gửi (VND): ");
        double soTienGui = scanner.nextDouble();

        System.out.print("Nhập lãi suất hàng năm (%): ");
        double laiSuatNam = scanner.nextDouble();

        System.out.print("Nhập số tháng gửi: ");
        int soThang = scanner.nextInt();

        double laiSuatThang = laiSuatNam / 12 / 100;
        double tienLai = soTienGui * laiSuatThang * soThang;
        double tongTien = soTienGui + tienLai;

        System.out.println("Tiền lãi: " + tienLai + " VND");
        System.out.println("Tổng số tiền cuối kỳ: " + tongTien + " VND");
    }
}
