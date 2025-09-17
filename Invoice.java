package SS10_ex05;

public class Invoice {
    // Field
    private String code;
    private double amount;
    // Constructor

    public Invoice() {
    }

    public Invoice(String code, double amount) {
        this.code = code;
        this.amount = amount;
    }
    // Method

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    @Override
    public String toString() {
        return " code: " + code + ", amount: " + amount;
    }
}
