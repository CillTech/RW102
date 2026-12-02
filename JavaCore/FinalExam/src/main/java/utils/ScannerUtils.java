package utils;

import java.util.Scanner;

public class ScannerUtils {
    private static final Scanner sc = new Scanner(System.in);

    // Email
    private static final String EMAIL_REGEX = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$";

    // Name
    private static final String FULLNAME_REGEX = "^[\\p{L}\\s]+$";


    // Nhập số nguyên dương
    public static int nhapSoNguyenDuong(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            try {
                int number = Integer.parseInt(input);
                if (number > 0) return number;
                System.out.println("Lỗi: Giá trị nhập phải là số nguyên dương (> 0)!");
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Vui lòng nhập số nguyên hợp lệ!");
            }
        }
    }

    // Kiểm tra định dạng email
    public static String nhapEmailHopLe(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("Lỗi: Nhập chuỗi không rỗng!");
            } else if (input.matches(EMAIL_REGEX)) {
                return input;
            } else System.out.println("Lỗi: Email không đúng định dạng!");
        }
    }

    // Kiểm tra độ dài password
    public static String nhapPasswordHopLe(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            if (input.length() >= 6 && input.length() <= 12) {
                return input;
            }
            System.out.println("Lỗi: Password phải có độ dài từ 6 tới 12 ký tự!");
        }
    }

    public static String nhapFullNameHopLe(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            if (!input.isEmpty() && input.matches(FULLNAME_REGEX)) {
                return input;
            }
            System.out.println("Lỗi: Họ và tên chỉ được chứa chữ cái, không được chứa số hoặc ký tự đặc biệt!");
        }
    }
}
