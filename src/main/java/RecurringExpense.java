import java.time.LocalDate;

public class RecurringExpense extends Expense {

    private final Recurrence reccurence;

    protected enum Recurrence {
        MONTHLY,
        YEARLY,
    }

    private Recurrence recurrence;

    public RecurringExpense(String label, double amount, LocalDate date, Recurrence recurence) {
        super(label, amount, date);
        this.reccurence = recurrence;
    }

    @Override
    public double getAmount() {
        return amount;
    }

    @Override
    public void showInfo(){
        System.out.println(toString() + "\nRecurrence : " + recurrence);
    }
}
