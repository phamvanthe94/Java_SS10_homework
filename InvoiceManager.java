package SS10_ex05;

import java.util.ArrayList;

public class InvoiceManager implements IManage<Invoice> {
    private ArrayList<Invoice> invoices = new ArrayList<>();

    @Override
    public void add(Invoice item) {
        invoices.add(item);
    }

    @Override
    public void update(int index, Invoice item) {
        if (index >= 0 && index < invoices.size()) {
            invoices.set(index, item);
        } else {
            System.err.println("index không hợp lệ !!");
        }

    }

    @Override
    public void delete(int index) {
        if (index >= 0 && index < invoices.size()) {
            invoices.remove(index);
        } else {
            System.err.println("Index không hợp lệ !!");
        }
    }

    @Override
    public void display() {
        if (invoices.isEmpty()) {
            System.err.println("Danh sách hóa đơn trống !!");
        } else {
            System.out.println("Danh sách hóa đơn :");
            for (int i = 0; i < invoices.size(); i++) {
                System.out.println((i + 1) + "." + invoices.get(i));
            }
        }

    }
}
