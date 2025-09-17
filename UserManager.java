package SS10_ex03;

import java.util.LinkedList;
import java.util.Scanner;

public class UserManager {

    private static LinkedList<User> userList = new LinkedList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        do {
            System.out.println("====== MENU ======");
            System.out.println("1.Thêm người dùng ");
            System.out.println("2.Xóa người dùng theo email");
            System.out.println("3.Hiển thị danh sách người dùng");
            System.out.println("4.Thoát");
            System.out.print("Lựa chọn của bạn :");

            try {
                int choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1:
                        addUser(scanner);
                        break;
                    case 2:
                        removeUser(scanner);
                        break;
                    case 3:
                        dishPlayUsers(scanner);
                        break;
                    case 4:
                        System.exit(0);
                        break;
                }
            } catch (NumberFormatException e) {
                System.err.println("Vui lòng nhập số hợp lệ !!");
                continue;
            }
        } while (true);
    }

    private static void addUser(Scanner scanner) {
        try {

            System.out.println("Nhập tên:");
            String name = scanner.nextLine();
            System.out.println("Nhập email:");
            String email = scanner.nextLine();
            System.out.println("Nhập số điện thoại");
            String phone = scanner.nextLine();
            User user = new User(name, email, phone);
            userList.add(user);
            System.out.println("Thêm người dùng thành công !");

        } catch (Exception e) {
            System.err.println("Lỗi khi thêm người dùng :" + e.getMessage());
        }
    }

    private static void removeUser(Scanner scanner) {
        System.out.println("Nhập email bạn muốn xóa : ");
        String email = scanner.nextLine();
        boolean found = false;
        for (User user : userList) {
            if (user.getEmail().equalsIgnoreCase(email)) {
                userList.remove(user);
                System.out.println("Xóa thành công người dùng có email : " + email);
                found = true;
                break;
            }
        }
        if (!found) {
            System.err.println("Không tìm thấy người dùng có email : " + email);
        }
    }

    private static void dishPlayUsers(Scanner scanner) {
        if (userList.isEmpty()) {
            System.out.println("Danh sách người dùng trống !");
        } else {
            System.out.println("== Danh sách người dùng ==");
            for (User user : userList) {
                System.out.println(user);
            }
        }
    }

}
