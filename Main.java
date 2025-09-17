package SS10_ex06;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        OrderManager manager = new OrderManager();
        do {
            System.out.println("===== QUẢN LÝ ĐƠN HÀNG =====");
            System.out.println("1. Thêm đơn hàng");
            System.out.println("2. Cập nhật đơn hàng");
            System.out.println("3. Xoá đơn hàng");
            System.out.println("4. Hiển thị danh sách đơn hàng");
            System.out.println("5. Thoát");
            System.out.print("Lựa chọn của bạn : ");
            try {
                int choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1:
                        System.out.println("Nhập mã đơn hàng:");
                        String id = scanner.nextLine();
                        System.out.println("Nhập tên khách hàng :");
                        String name = scanner.nextLine();
                        manager.add(new Order(id, name));
                        break;
                    case 2:
                        manager.display();
                        System.out.println("Nhập ví trí cần sửa : ");
                        int indexUpdate = Integer.parseInt(scanner.nextLine()) - 1;
                        System.out.println("Nhập mã đơn hàng mới : ");
                        String newId = scanner.nextLine();
                        System.out.println("Nhập tên khách mới:");
                        String newName = scanner.nextLine();
                        manager.update(indexUpdate, new Order(newId, newName));
                        break;
                    case 3:
                        manager.display();
                        System.out.println("Nhập vị trí cần xóa :");
                        int indexDelete = Integer.parseInt(scanner.nextLine()) - 1;
                        manager.delete(indexDelete);
                        break;
                    case 4:
                        manager.display();
                        break;
                    case 5:
                        System.exit(0);
                        break;
                    default:
                        System.err.println("Hãy nhập từ 1 - 5 !");
                }
            } catch (Exception e) {
                System.err.println("Lỗi : " + e.getMessage());
            }
        } while (true);
    }
}
