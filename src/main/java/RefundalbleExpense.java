import java.time.LocalDate;

public class RefundalbleExpense extends Expense {

    boolean refunded;
    protected RefundalbleExpense(String label, double amount, LocalDate date, boolean refunded) {
        super(label, amount, date);
        this.refunded = false;
    }

    public boolean isRefunded() {
        return refunded;
    }
    public void refund() {
        refunded = true;
    }

    @Override
    public void showInfo() {
        System.out.println(toString());
    }
}
