package SS10_ex06;

public class Order {
    // Field
    private String orderId;
    private String customerName;
    // Constructor

    public Order() {
    }

    public Order(String orderId, String customerName) {
        this.orderId = orderId;
        this.customerName = customerName;
    }
    // Method


    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    @Override
    public String toString() {
        return "OrderId : " + orderId + ", CustomerName : " + customerName;
    }
}
