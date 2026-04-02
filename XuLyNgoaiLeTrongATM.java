package Gioi01;

import java.util.Scanner;

public class XuLyNgoaiLeTrongATM {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double balance = 1_000_000.0;
        final double MIN_BALANCE = 50_000.0;

        System.out.println("=== CHƯƠNG TRÌNH MÔ PHỎNG RÚT TIỀN ===");
        System.out.printf("Số dư hiện tại: %,.0f đồng\n", balance);

        while (true) {
            System.out.println("\n---------------------------------------");
            System.out.print("Nhập số tiền muốn rút (hoặc nhập '0' để thoát): ");
            String input = scanner.nextLine();

            if (input.equals("0")) {
                System.out.println("Cảm ơn bạn đã sử dụng dịch vụ!");
                break;
            }

            try {
                double withdrawalAmount = Double.parseDouble(input);
                if (withdrawalAmount < 0) {
                    System.out.println("Lỗi: Số tiền rút không thể âm!");
                    continue;
                }

                if (withdrawalAmount > balance) {
                    System.out.println("Lỗi: Số tiền rút vượt quá số dư!");
                }
                else if (balance - withdrawalAmount < MIN_BALANCE) {
                    System.out.println("Lỗi: Tài khoản phải duy trì số dư tối thiểu 50.000 đồng!");
                }
                else {
                    balance -= withdrawalAmount;
                    System.out.println(">>> RÚT TIỀN THÀNH CÔNG! <<<");
                    System.out.printf("Số tiền đã rút: %,.0f đồng\n", withdrawalAmount);
                    System.out.printf("Số dư còn lại trong tài khoản: %,.0f đồng\n", balance);
                }

            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Vui lòng nhập một số hợp lệ!");
            }
        }

        scanner.close();
    }
}
