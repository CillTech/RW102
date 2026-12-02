package frontend;

import backend.controller.UserController;
import entity.Admin;
import entity.Employee;
import entity.Manager;
import entity.User;
import utils.ScannerUtils;

import java.util.List;

public class Function {
    private final UserController userController = new UserController();

    public void menu() {
        while (true) {
            System.out.println("\n================ QUẢN LÝ DỰ ÁN VTI ================");
            System.out.println("1. In danh sách toàn bộ User");
            System.out.println("2. In danh sách Employee & Manager theo Project ID");
            System.out.println("3. Đăng nhập Admin");
            System.out.println("4. Tạo mới Employee");
            System.out.println("5. Thoát chương trình");
            System.out.println("===================================================");

            int choice = ScannerUtils.nhapSoNguyenDuong("Mời bạn chọn chức năng (1-5): ");
            switch (choice) {
                case 1:
                    inTatCaUser();
                    break;
                case 2:
                    inUserTheoProjectId();
                    break;
                case 3:
                    dangNhapAdmin();
                    break;
                case 4:
                    taoEmployee();
                    break;
                case 5:
                    System.out.println("Đã thoát chương trình!");
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ, vui lòng chọn từ 1 đến 5.");
            }
        }
    }

    public void inTatCaUser() {
        System.out.println("\n--- DANH SÁCH TOÀN BỘ USER TRONG HỆ THỐNG ---");
        List<User> list = userController.layTatCaUser();

        if (list.isEmpty()) {
            System.out.println(">> Cơ sở dữ liệu chưa có User nào!");
            return;
        }

        System.out.println("+----+-------------------------+--------------------------+------------+------------+--------------+---------------------------+");
        System.out.printf("| %-2s | %-23s | %-24s | %-10s | %-10s | %-12s | %-25s |\n",
                "ID", "Họ và Tên", "Email", "Chức vụ", "Project ID", "Kinh nghiệm", "Kỹ năng chuyên môn");
        System.out.println("+----+-------------------------+--------------------------+------------+------------+--------------+---------------------------+");

        for (User u : list) {
            String pIdStr = "-";
            String expStr = "-";
            String skillStr = "-";

            if (u instanceof Manager) {
                pIdStr = String.valueOf(((Manager) u).getProjectId());
                expStr = ((Manager) u).getExpInYear() + " năm";
            } else if (u instanceof Employee) {
                pIdStr = ((Employee) u).getProjectId() != null ? String.valueOf(((Employee) u).getProjectId()) : "-";
                skillStr = ((Employee) u).getProSkill() != null ? ((Employee) u).getProSkill() : "-";
            }

            System.out.printf("| %-2d | %-23s | %-24s | %-10s | %-10s | %-12s | %-25s |\n",
                    u.getId(),
                    u.getFullName(),
                    u.getEmail(),
                    u.getRole() != null ? u.getRole().name() : "-",
                    pIdStr,
                    expStr,
                    skillStr);
        }
        System.out.println("+----+-------------------------+--------------------------+------------+------------+--------------+---------------------------+");
    }

    public void inUserTheoProjectId() {
        System.out.println("\n--- TÌM KIẾM NHÂN SỰ THEO PROJECT ID ---");
        int projectId = ScannerUtils.nhapSoNguyenDuong("Nhập ID dự án cần tìm: ");

        List<User> list = userController.layUserTheoProjectId(projectId);
        if (list.isEmpty()) {
            System.out.println("Không tìm thấy nhân sự nào thuộc dự án ID: " + projectId);
            return;
        }

        System.out.println("\nDanh sách nhân sự thuộc dự án ID " + projectId + ":");
        System.out.println("+----+-------------------------+--------------------------+------------+--------------+---------------------------+");
        System.out.printf("| %-2s | %-23s | %-24s | %-10s | %-12s | %-25s |\n",
                "ID", "Họ và Tên", "Email", "Chức vụ", "Kinh nghiệm", "Kỹ năng chuyên môn");
        System.out.println("+----+-------------------------+--------------------------+------------+--------------+---------------------------+");

        for (User user : list) {
            String expStr = "-";
            String skillStr = "-";

            if (user instanceof Manager) {
                expStr = ((Manager) user).getExpInYear() + " năm";
            } else if (user instanceof Employee) {
                skillStr = ((Employee) user).getProSkill() != null ? ((Employee) user).getProSkill() : "-";
            }

            System.out.printf("| %-2d | %-23s | %-24s | %-10s | %-12s | %-25s |\n",
                    user.getId(),
                    user.getFullName(),
                    user.getEmail(),
                    user.getRole() != null ? user.getRole().name() : "-",
                    expStr,
                    skillStr);
        }
        System.out.println("+----+----------------------+--------------------------+------------+--------------+---------------------------+");
    }

    public void dangNhapAdmin() {
        System.out.println("\n--- ĐĂNG NHẬP ADMIN ---");
        String email = ScannerUtils.nhapEmailHopLe("Nhập Email: ");
        String password = ScannerUtils.nhapPasswordHopLe("Nhập Password: ");

        Admin admin = userController.loginAdmin(email, password);
        if (admin != null) {
            System.out.println("\nĐăng nhập Admin thành công!");
            System.out.println("Admin: " + admin.getFullName() + " (" + admin.getEmail() + ")");
        } else {
            System.out.println("\nĐăng nhập thất bại: Sai email/password hoặc tài khoản không có quyền Admin!");
        }
    }

    public void taoEmployee() {
        System.out.println("\n--- TẠO TÀI KHOẢN EMPLOYEE MỚI ---");
        String fullName = ScannerUtils.nhapFullNameHopLe("Nhập họ và tên: ");

        String email;
        while (true) {
            email = ScannerUtils.nhapEmailHopLe("Nhập Email: ");
            if (userController.isEmailTonTai(email)) {
                System.out.println("Lỗi: Email này đã tồn tại trong hệ thống! Vui lòng nhập lại.");
            } else {
                break;
            }
        }

        boolean thanhCong = userController.taoEmployeeMoi(fullName, email);
        if (thanhCong) {
            System.out.println("\nTạo tài khoản Employee thành công!");
            System.out.println("Thông tin: Full Name = " + fullName + " | Email = " + email + " | Password mặc định = 123456");
        } else {
            System.out.println("\nThất bại: Lỗi hệ thống khi tạo tài khoản!");
        }
    }
}