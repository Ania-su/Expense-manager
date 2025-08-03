import java.time.LocalDate;

public abstract class Expense {
    protected String label;
    protected double amount;
    protected LocalDate date;

    protected Expense(String label, double amount, LocalDate date) {
        this.label = label;
        this.amount = amount;
        this.date = date;
    }

    public boolean isLargeExpense() {
        if (amount > 100.0) {
            return true;
        }
        return false;
    }

    public String toString() {
        return "Your expense: " + label + "\nAmount : " + amount + "\nDate : " + date;
    }

    public void showInfo(){
        System.out.println(toString());
    };

    public String getLabel() {
        return label;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDate getDate() {
        return date;
    }

}
