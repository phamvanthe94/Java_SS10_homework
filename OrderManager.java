package SS10_ex06;

import java.util.ArrayList;

public class OrderManager implements IManage<Order> {
    private ArrayList<Order> orders = new ArrayList<>();


    @Override
    public void add(Order order) {
        orders.add(order);
        System.out.println("Đã thêm đơn hàng");

    }

    @Override
    public void update(int index, Order order) {
        if (index >= 0 && index < orders.size()) {
            orders.set(index, order);
            System.out.println("Đã cập nhật đơn hàng !");
        } else {
            System.err.println("Index không hợp lệ !");
        }

    }

    @Override
    public void delete(int index) {
        if (index >= 0 && index < orders.size()) {
            orders.remove(index);
            System.out.println("Đã xóa đơn hàng!");
        } else {
            System.err.println("Index không hợp lệ !");
        }

    }

    @Override
    public void display() {
        if (orders.isEmpty()) {
            System.err.println("Danh sách đơn hàng trống");
        } else {
            System.out.println("Danh sách đơn hàng :");
            for (int i = 0; i < orders.size(); i++) {
                System.out.println((i + 1) + ". " + orders.get(i));
            }
        }

    }
}
